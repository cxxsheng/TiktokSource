package com.ss.android.ugc.aweme.shortvideo.edit.cover;

import X.C091W;
import X.InterfaceC731200SfT;
import androidx.collection.RenamedArrayMap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverBean;
import com.ss.android.ugc.aweme.shortvideo.edit.cover.AICoverManager;
import com.ss.android.ugc.aweme.shortvideo.model.FrameItem;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class AICoverManager {
    public static final ArrayList<String> LIZ = CollectionsKt__CollectionsKt.arrayListOf("video_frame_highlight", "tt_face", "tt_face_extra", "nodehub_image_saliency", "ocr_det_lite");
    public static final RenamedArrayMap<String, RecommendCoverBean> LIZIZ;
    public static final RenamedArrayMap<String, Boolean> LIZJ;
    public static volatile State LIZLLL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State END;
        public static final State EXTRACT;
        public static final State EXTRACT_DONE;
        public static final State REQUEST;
        public static final State UNKNOWN;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("UNKNOWN", 0);
            UNKNOWN = state;
            State state2 = new State("EXTRACT", 1);
            EXTRACT = state2;
            State state3 = new State("EXTRACT_DONE", 2);
            EXTRACT_DONE = state3;
            State state4 = new State("REQUEST", 3);
            REQUEST = state4;
            State state5 = new State("END", 4);
            END = state5;
            State[] stateArr = {state, state2, state3, state4, state5};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    static {
        new RenamedArrayMap();
        LIZIZ = new RenamedArrayMap<>();
        LIZJ = new RenamedArrayMap<>();
        LIZLLL = State.UNKNOWN;
    }

    public static void LIZIZ(final int i, String zipUrl, final Function1 onSuccess) {
        Intrinsics.checkNotNullParameter(zipUrl, "zipUrl");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        ((CoverRecommendApi) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), CoverRecommendApi.class, 1309, null)).getImageInfo(zipUrl, 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C091W>() { // from class: X.08DY
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onNext(C091W c091w) {
                C091W response = c091w;
                Intrinsics.checkNotNullParameter(response, "response");
                onSuccess.invoke(Integer.valueOf(response.LIZ()));
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                ArrayList<String> arrayList = AICoverManager.LIZ;
                int i2 = i;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("listCount", i2);
                    jSONObject.put(PushMessageHelper.ERROR_MESSAGE, e.toString());
                    TerminalMonitor.monitorStatusRate("ai_cover_success_rate", 1, jSONObject);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.edi.cov.aic7", "moaicovfai", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
    }

    public static void LIZ(InterfaceC731200SfT model, List frameItemList, int i) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(frameItemList, "frameItemList");
        ArrayList arrayList = (ArrayList) frameItemList;
        int size = arrayList.size();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("listCount", size);
            jSONObject.put("order_index", i);
            TerminalMonitor.monitorStatusRate("ai_cover_success_rate", 0, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.edi.cov.aic7", "moaicovsu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if ((!frameItemList.isEmpty()) && i >= 0 && i < arrayList.size()) {
            long timeStamp = ((FrameItem) arrayList.get(i)).getTimeStamp();
            if (timeStamp != -1) {
                model.LIZ(timeStamp / 1000, i);
            }
        }
    }
}

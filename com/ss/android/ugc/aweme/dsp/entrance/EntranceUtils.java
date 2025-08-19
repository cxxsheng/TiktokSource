package com.ss.android.ugc.aweme.dsp.entrance;

import X.C19883912kE;
import X.C2191451Aiy;
import X.C2191621AjF;
import X.C2194861AoT;
import X.C2198151Atm;
import Y.AConsumerS133S0100000_46;
import Y.AFunctionS477S0100000_46;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.common.repo.DspRepository;
import com.ss.android.ugc.aweme.dsp.common.utils.RxJavaExtensionKt;
import com.ss.android.ugc.aweme.external.AggregatedParams;
import com.ss.android.ugc.aweme.external.RequestParam;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.media.Video;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.AutoPlaylistDetailResponse;
import com.ss.android.ugc.aweme.miniluna.repo.LunaRepository;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.AFLambdaS460S0000000_46;
import kotlin.jvm.internal.ALambdaS170S1100000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes42.dex */
public final class EntranceUtils {
    public static final EntranceUtils LIZ = new EntranceUtils();

    public static void LJI(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, io.reactivex.subjects.BehaviorSubject<java.util.List<com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable>>] */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, io.reactivex.subjects.BehaviorSubject, java.lang.Object] */
    public static void LIZLLL(MDPageKey mDPageKey, RequestParam param) {
        String lunaVideoId;
        Intrinsics.checkNotNullParameter(param, "param");
        if (mDPageKey == null || (lunaVideoId = param.getLunaVideoId()) == null) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? Create = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(Create, "create(...)");
        objectRef.element = Create;
        ?? r0 = C2191621AjF.LIZJ(mDPageKey).LJII;
        if (r0 != 0) {
            objectRef.element = r0;
        } else {
            C2191621AjF.LIZJ(mDPageKey).LJII = (BehaviorSubject) objectRef.element;
        }
        C2194861AoT c2194861AoT = LunaRepository.LIZ;
        Video video = new Video();
        video.setVideoId(lunaVideoId);
        RxExtKt.io2main(LunaRepository.LJIIIZ(video)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(objectRef, (Ref.ObjectRef<BehaviorSubject<AutoPlaylistDetailResponse>>) 239), 40), new AConsumerS133S0100000_46((Function1) new ALambdaS893S0100000_9(objectRef, (Ref.ObjectRef<Creation>) 150), 40));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, io.reactivex.subjects.BehaviorSubject<java.util.List<com.ss.android.ugc.aweme.musicdsp.MDMediaStruct>>] */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, io.reactivex.subjects.BehaviorSubject, java.lang.Object] */
    public static void LJ(MDPageKey mDPageKey, RequestParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (mDPageKey == null) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? Create = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(Create, "create(...)");
        objectRef.element = Create;
        ?? r0 = C2191621AjF.LIZJ(mDPageKey).LJI;
        if (r0 != 0) {
            objectRef.element = r0;
        } else {
            C2191621AjF.LIZJ(mDPageKey).LJI = (BehaviorSubject) objectRef.element;
        }
        RxJavaExtensionKt.LIZJ(RxJavaExtensionKt.LJ(C19883912kE.LIZ.getMusicDetail(param.getMusicId(), param.getScene()))).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(param, (RequestParam) objectRef, (Ref.ObjectRef<BehaviorSubject<List<MDMediaStruct>>>) 48), 40), new AConsumerS133S0100000_46((Function1) new ALambdaS893S0100000_9(objectRef, (Ref.ObjectRef<Creation>) 151), 40));
    }

    public static void LJFF(MDPageKey mDPageKey, RequestParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        switch (C2191451Aiy.LIZ[param.getRequestType().ordinal()]) {
            case 1:
                LIZ(mDPageKey, param.getSecUserId());
                return;
            case 2:
            case 3:
                LJ(mDPageKey, param);
                return;
            case 4:
                LIZIZ(mDPageKey, param, "");
                return;
            case 5:
                LIZLLL(mDPageKey, param);
                return;
            case 6:
                LIZJ(mDPageKey, param.getLunaTrackIdList(), param.getAggregatedParams());
                return;
            case 7:
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, java.lang.String] */
    public static void LIZ(MDPageKey mDPageKey, String str) {
        if (mDPageKey == null) {
            return;
        }
        if (TextUtils.isEmpty(str) && !AccountProxyService.userService().isLogin()) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = str;
        if (str == 0) {
            objectRef.element = AccountProxyService.userService().getCurSecUserId();
        }
        if (C2191621AjF.LIZJ(mDPageKey).LJI == null) {
            BehaviorSubject<List<MDMediaStruct>> behaviorSubjectCreate = BehaviorSubject.create();
            Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
            C2191621AjF.LIZJ(mDPageKey).LJI = behaviorSubjectCreate;
        }
        Observable map = DspRepository.LJIIIIZZ(0, 15, (String) objectRef.element, false, 15, 9).subscribeOn(Schedulers.io()).onErrorReturn(new AFunctionS477S0100000_46(AFLambdaS386S0000000_28.get$arr$(53), 6)).map(new AFunctionS477S0100000_46(new ALambdaS518S0200000_46(mDPageKey, (MDPageKey) objectRef, (Ref.ObjectRef<String>) 44), 6));
        Observable observableOnErrorReturn = DspRepository.LJFF((String) objectRef.element).subscribeOn(Schedulers.io()).onErrorReturn(new AFunctionS477S0100000_46(AFLambdaS403S0000000_44.get$arr$(129), 6));
        final AFLambdaS460S0000000_46 aFLambdaS460S0000000_46 = AFLambdaS460S0000000_46.get$arr$(3);
        Observable.zip(map, observableOnErrorReturn, new BiFunction(aFLambdaS460S0000000_46) { // from class: X.1AiJ
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS460S0000000_46, "function");
                this.LIZ = aFLambdaS460S0000000_46;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(mDPageKey, (MDPageKey) objectRef, (Ref.ObjectRef<String>) 45), 40));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, io.reactivex.subjects.BehaviorSubject<java.util.List<com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable>>] */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, io.reactivex.subjects.BehaviorSubject, java.lang.Object] */
    public static void LIZIZ(MDPageKey mDPageKey, RequestParam param, String showCoverLunaAnchorScene) {
        String lunaDetailTrackId;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(showCoverLunaAnchorScene, "showCoverLunaAnchorScene");
        if (mDPageKey == null || (lunaDetailTrackId = param.getLunaDetailTrackId()) == null) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? Create = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(Create, "create(...)");
        objectRef.element = Create;
        ?? r0 = C2191621AjF.LIZJ(mDPageKey).LJII;
        if (r0 != 0) {
            objectRef.element = r0;
        } else {
            C2191621AjF.LIZJ(mDPageKey).LJII = (BehaviorSubject) objectRef.element;
        }
        C2194861AoT c2194861AoT = LunaRepository.LIZ;
        Track track = new Track();
        track.setId(lunaDetailTrackId);
        RxExtKt.io2main(LunaRepository.LJIIIIZZ(track, null, showCoverLunaAnchorScene)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(objectRef, (Ref.ObjectRef<BehaviorSubject<List<IPlayable>>>) param, (RequestParam) 46), 40), new AConsumerS133S0100000_46((Function1) new ALambdaS170S1100000_46(objectRef, (Ref.ObjectRef<BehaviorSubject<List<IPlayable>>>) lunaDetailTrackId, (String) 3), 40));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, io.reactivex.subjects.BehaviorSubject<java.util.List<com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable>>] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.1Ahr] */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, io.reactivex.subjects.BehaviorSubject, java.lang.Object] */
    public static void LIZJ(MDPageKey mDPageKey, final List trackIds, AggregatedParams aggregatedParams) {
        if (mDPageKey != null && trackIds != null && !trackIds.isEmpty()) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? Create = BehaviorSubject.create();
            Intrinsics.checkNotNullExpressionValue(Create, "create(...)");
            objectRef.element = Create;
            ?? r0 = C2191621AjF.LIZJ(mDPageKey).LJII;
            if (r0 != 0) {
                objectRef.element = r0;
            } else {
                C2191621AjF.LIZJ(mDPageKey).LJII = (BehaviorSubject) objectRef.element;
            }
            C2194861AoT c2194861AoT = LunaRepository.LIZ;
            Intrinsics.checkNotNullParameter(trackIds, "trackIds");
            RxExtKt.io2main(C2198151Atm.LIZ.getTrackListResponse(new Object(trackIds) { // from class: X.1Ahr

                @SerializedName("track_ids")
                public final List<String> LIZ;

                {
                    Intrinsics.checkNotNullParameter(trackIds, "trackIds");
                    this.LIZ = trackIds;
                }
            })).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(objectRef, (Ref.ObjectRef<BehaviorSubject<List<IPlayable>>>) aggregatedParams, (AggregatedParams) 47), 40), new AConsumerS133S0100000_46((Function1) new ALambdaS893S0100000_9(objectRef, (Ref.ObjectRef<Creation>) 149), 40));
        }
    }
}

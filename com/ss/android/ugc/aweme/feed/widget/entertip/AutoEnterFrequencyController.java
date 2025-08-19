package com.ss.android.ugc.aweme.feed.widget.entertip;

import X.AbstractC916920ZrL;
import X.C915890Zpg;
import X.C916910ZrK;
import X.C919260Zv7;
import X.C921650Zyy;
import X.InterfaceC1616790s4A;
import Y.AConsumerS109S0100000_22;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewGuide;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.ss.android.ugc.aweme.feed.autoenter.AutoEnterFrequencyControlManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class AutoEnterFrequencyController {
    public final VHPreviewContext LIZ;
    public final CompositeDisposable LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public final List<String> LJ;
    public Aweme LJFF;

    public final boolean LIZ() {
        Room roomLIZ;
        Aweme aweme = this.LJFF;
        if (aweme == null || (roomLIZ = AwemeUtilsKt.LIZ(aweme)) == null) {
            return false;
        }
        if (this.LJ.contains(this.LIZ.j)) {
            List<String> list = LiveAutoEnterUtils.LIZ;
            if (!LiveAutoEnterUtils.LIZLLL(this.LIZ, this.LJFF)) {
                return false;
            }
            List<String> list2 = AutoEnterFrequencyControlManager.LIZ;
            if (!AutoEnterFrequencyControlManager.LIZ(new C919260Zv7(roomLIZ.getRoomId(), this.LIZ.j))) {
                return false;
            }
            return true;
        }
        List<String> list3 = LiveAutoEnterUtils.LIZ;
        if (!LiveAutoEnterUtils.LIZLLL(this.LIZ, this.LJFF) || !roomLIZ.enableAutoEnter) {
            return false;
        }
        Lazy lazy = AutoEnterFreqControlUtils.LIZ;
        if (!AutoEnterFreqControlUtils.LIZ(this.LIZ, this.LJFF)) {
            return false;
        }
        return true;
    }

    public final void LIZIZ(Boolean bool, String str) {
        Long lValueOf;
        PreviewExposeData previewExposeData;
        PreviewGuide previewGuide;
        String str2;
        Aweme aweme = this.LJFF;
        if (aweme != null) {
            LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme);
            liveLogParamLJFF.LIZ = this.LIZ.j;
            liveLogParamLJFF.LIZIZ = "live_cell";
            liveLogParamLJFF.LJ = "click";
            if (AppContextManager.INSTANCE.isHotsoon() && Intrinsics.areEqual("homepage_hot", this.LIZ.j)) {
                liveLogParamLJFF.LIZJ("homepage_hot_scene", "recommend");
            }
            liveLogParamLJFF.LIZJ("cancel_type", str);
            if (bool != null) {
                boolean zBooleanValue = bool.booleanValue();
                TransmitHandler transmitHandler = C915890Zpg.LIZ;
                if (zBooleanValue) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                liveLogParamLJFF.LIZJ("is_continuous_cancel", str2);
            }
            Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
            if (roomLIZ != null && (previewExposeData = roomLIZ.exposeData) != null && (previewGuide = previewExposeData.getPreviewGuide()) != null) {
                lValueOf = Long.valueOf(previewGuide.getType());
            } else {
                lValueOf = null;
            }
            liveLogParamLJFF.LIZIZ(lValueOf, "guide_area_type");
            C921650Zyy.LIZ.LIZIZ("livesdk_timing_cancel", liveLogParamLJFF);
        }
    }

    public AutoEnterFrequencyController(VHPreviewContext previewContext, C916910ZrK c916910ZrK) {
        InterfaceC1616790s4A<AbstractC916920ZrL> interfaceC1616790s4AZk1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(previewContext, "previewContext");
        this.LIZ = previewContext;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LIZIZ = compositeDisposable;
        this.LJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_xlive", "homepage_tablive"});
        Disposable disposableSubscribe2 = previewContext.getVhEvent().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 508), 189));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        compositeDisposable.add(disposableSubscribe2);
        if (c916910ZrK != null && (interfaceC1616790s4AZk1 = c916910ZrK.Zk1()) != null && (publishSubjectOnEvent = interfaceC1616790s4AZk1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 509), 189))) != null) {
            compositeDisposable.add(disposableSubscribe);
        }
        Disposable disposableSubscribe3 = previewContext.cl1().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR), 189));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
        compositeDisposable.add(disposableSubscribe3);
    }
}

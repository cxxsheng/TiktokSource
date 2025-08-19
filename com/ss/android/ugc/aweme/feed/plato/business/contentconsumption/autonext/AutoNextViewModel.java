package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext;

import X.C1670810tTI;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.plato.business.pad.palycontrol.autoplay.data.PadAutoPlayKeva;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AutoNextViewModel extends QViewModel {
    public static final C1670810tTI e = new C1670810tTI();
    public final Lazy a = LazyKt__LazyJVMKt.lazy((AutoNextViewModel$autoNextMode$2) new Function0<QLiveData<Boolean>>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextViewModel$autoNextMode$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ QLiveData<Boolean> invoke() {
            QLiveData<Boolean> qLiveData = new QLiveData<>();
            qLiveData.postValue(Boolean.FALSE);
            return qLiveData;
        }
    });
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(315));
    public final EventMapBuilder c;
    public final Lazy d;

    public final QLiveData<Boolean> Yk1() {
        return (QLiveData) this.b.getValue();
    }

    public final boolean Zk1() {
        return Intrinsics.areEqual(Yk1().getValue(), Boolean.TRUE);
    }

    public AutoNextViewModel() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        this.c = eventMapBuilderNewBuilder;
        this.d = LazyKt__LazyJVMKt.lazy((AutoNextViewModel$resumeAutoNextMode$2) new Function0<QLiveData<String>>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextViewModel$resumeAutoNextMode$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ QLiveData<String> invoke() {
                return new QLiveData<>();
            }
        });
    }

    public final void al1(String from, QLiveData<Boolean> mode) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Boolean value = mode.getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool)) {
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                mode.setValue(bool);
            } else {
                mode.postValue(bool);
            }
            DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1119c9);
            boolean zIsInPadLandscapeMode = IPadCommonServiceDelegate.INSTANCE.isInPadLandscapeMode();
            EventMapBuilder eventMapBuilder = this.c;
            eventMapBuilder.appendParam("click_from", from);
            eventMapBuilder.appendParam("is_pad_landscape", zIsInPadLandscapeMode ? 1 : 0);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("turn_on_autoslide", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextViewModel", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextViewModel", "open", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/kiwi/viewmodel/QLiveData;)V", "0");
        }
    }

    public final void bl1(String from, String enterFrom, String str, String str2, String str3) {
        boolean zLIZIZ;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Boolean value = Yk1().getValue();
        if (value != null) {
            zLIZIZ = value.booleanValue();
        } else {
            e.getClass();
            zLIZIZ = C1670810tTI.LIZIZ();
        }
        if (zLIZIZ) {
            EventMapBuilder eventMapBuilder = this.c;
            eventMapBuilder.appendParam("enter_from", enterFrom);
            eventMapBuilder.appendParam("group_id", str);
            eventMapBuilder.appendParam("author_id", str2);
            eventMapBuilder.appendParam("impr_id", str3);
            QLiveData<Boolean> mode = Yk1();
            Intrinsics.checkNotNullParameter(mode, "mode");
            if (Intrinsics.areEqual(mode.getValue(), Boolean.TRUE)) {
                if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                    mode.setValue(Boolean.FALSE);
                } else {
                    mode.postValue(Boolean.FALSE);
                }
                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1119c7);
                boolean zIsInPadLandscapeMode = IPadCommonServiceDelegate.INSTANCE.isInPadLandscapeMode();
                EventMapBuilder eventMapBuilder2 = this.c;
                eventMapBuilder2.appendParam("click_from", from);
                eventMapBuilder2.appendParam("is_pad_landscape", zIsInPadLandscapeMode ? 1 : 0);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("turn_off_autoslide", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextViewModel", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextViewModel", "close", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/kiwi/viewmodel/QLiveData;)V", "0");
            }
        } else {
            EventMapBuilder eventMapBuilder3 = this.c;
            eventMapBuilder3.appendParam("enter_from", enterFrom);
            eventMapBuilder3.appendParam("group_id", str);
            eventMapBuilder3.appendParam("author_id", str2);
            eventMapBuilder3.appendParam("impr_id", str3);
            al1(from, Yk1());
        }
        PadAutoPlayKeva.LIZIZ("pad_auto_play_enable_key", !zLIZIZ);
    }
}

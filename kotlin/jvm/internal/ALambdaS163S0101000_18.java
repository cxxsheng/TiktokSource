package kotlin.jvm.internal;

import X.InterfaceC679930Qey;
import X.InterfaceC757120TgB;
import android.view.LayoutInflater;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.livephoto.SingleLiveToMp4Convertor;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.AnchorsSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.CoCreateSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.PermissionSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.VideoSyncSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.VideoSyncSettingItemV2;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishButtonSettingItem;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes11.dex */
public class ALambdaS163S0101000_18 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S0101000_18(CoCreateSettingItem coCreateSettingItem, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = coCreateSettingItem;
        this.i1 = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS163S0101000_18 aLambdaS163S0101000_18) {
        CreativeStyleToastFactory.LIZIZ(aLambdaS163S0101000_18.i1, ((SingleLiveToMp4Convertor) aLambdaS163S0101000_18.l0).LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS163S0101000_18 aLambdaS163S0101000_18) {
        return ALambdaS849S0100000_18.invoke$inflate$0((AnchorsSettingItem) aLambdaS163S0101000_18.l0, aLambdaS163S0101000_18.i1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS163S0101000_18 aLambdaS163S0101000_18) {
        return ALambdaS849S0100000_18.invoke$inflate$1((CoCreateSettingItem) aLambdaS163S0101000_18.l0, aLambdaS163S0101000_18.i1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS163S0101000_18 aLambdaS163S0101000_18) {
        return ALambdaS849S0100000_18.invoke$inflate$2((PermissionSettingItem) aLambdaS163S0101000_18.l0, aLambdaS163S0101000_18.i1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS163S0101000_18 aLambdaS163S0101000_18) {
        return ALambdaS849S0100000_18.invoke$inflate$3((VideoSyncSettingItem) aLambdaS163S0101000_18.l0, aLambdaS163S0101000_18.i1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS163S0101000_18 aLambdaS163S0101000_18) {
        InterfaceC679930Qey interfaceC679930Qey = (InterfaceC679930Qey) aLambdaS163S0101000_18.l0;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.T1(aLambdaS163S0101000_18.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS163S0101000_18 aLambdaS163S0101000_18) {
        InterfaceC757120TgB interfaceC757120TgB = (InterfaceC757120TgB) aLambdaS163S0101000_18.l0;
        if (interfaceC757120TgB != null) {
            interfaceC757120TgB.onProgress(aLambdaS163S0101000_18.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS163S0101000_18 aLambdaS163S0101000_18) throws Throwable {
        VideoSyncSettingItemV2 videoSyncSettingItemV2 = (VideoSyncSettingItemV2) aLambdaS163S0101000_18.l0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(videoSyncSettingItemV2.LIZIZ.getActivity()), aLambdaS163S0101000_18.i1, null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS163S0101000_18 aLambdaS163S0101000_18) throws Throwable {
        BasePublishButtonSettingItem basePublishButtonSettingItem = (BasePublishButtonSettingItem) aLambdaS163S0101000_18.l0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(basePublishButtonSettingItem.LIZIZ.getActivity()), aLambdaS163S0101000_18.i1, null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S0101000_18(PermissionSettingItem permissionSettingItem, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = permissionSettingItem;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S0101000_18(VideoSyncSettingItem videoSyncSettingItem, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = videoSyncSettingItem;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S0101000_18(SingleLiveToMp4Convertor singleLiveToMp4Convertor, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = singleLiveToMp4Convertor;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S0101000_18(InterfaceC757120TgB interfaceC757120TgB, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = interfaceC757120TgB;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S0101000_18(VideoSyncSettingItemV2 videoSyncSettingItemV2, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = videoSyncSettingItemV2;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S0101000_18(InterfaceC679930Qey interfaceC679930Qey, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = interfaceC679930Qey;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS163S0101000_18(BasePublishButtonSettingItem basePublishButtonSettingItem, BasePublishButtonSettingItem<API> basePublishButtonSettingItem2, int i) {
        super(0);
        this.$t = i;
        this.l0 = basePublishButtonSettingItem;
        this.i1 = basePublishButtonSettingItem2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS163S0101000_18(AnchorsSettingItem anchorsSettingItem, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = anchorsSettingItem;
        this.i1 = i;
    }
}

package kotlin.jvm.internal;

import X.C1052803xL;
import X.C1243104mw;
import X.C1262004pz;
import X.C13308052p;
import X.C1386305Ny;
import X.C1386405Nz;
import X.C1402430mUQ;
import X.C1866710yZG;
import X.C817760Vvn;
import X.C925350a4w;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.notification.disturb.NoticeMuteSettingDialog;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeConfigStruct;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeSubscribeStruct;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes23.dex */
public class ALambdaS57S0201000_2 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS57S0201000_2 aLambdaS57S0201000_2, Object obj) {
        ((NoticeConfigStruct) aLambdaS57S0201000_2.l0).LIZLLL(aLambdaS57S0201000_2.i2);
        ((C1262004pz) aLambdaS57S0201000_2.l1).h2(aLambdaS57S0201000_2.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS57S0201000_2 aLambdaS57S0201000_2, Object obj) {
        Integer num = (Integer) obj;
        if (((C1402430mUQ) aLambdaS57S0201000_2.l0) != null) {
            Intrinsics.checkNotNull(num);
            num.intValue();
        }
        Function2 function2 = (Function2) aLambdaS57S0201000_2.l1;
        if (function2 != null) {
            Integer numValueOf = Integer.valueOf(aLambdaS57S0201000_2.i2);
            Intrinsics.checkNotNull(num);
            function2.invoke(numValueOf, num);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS57S0201000_2 aLambdaS57S0201000_2, Object obj) {
        C925350a4w it = (C925350a4w) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Function3<C925350a4w, String, PageFinder, Unit> function3 = ((C13308052p) aLambdaS57S0201000_2.l1).b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c7235.d15416_i");
        sb.append(aLambdaS57S0201000_2.i2 + 1);
        String strRelease = StringBuilderCache.release(sb);
        PageFinder pageFinderVia = PageFinder.via((View) aLambdaS57S0201000_2.l0);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        function3.invoke(it, strRelease, pageFinderVia);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS57S0201000_2 aLambdaS57S0201000_2, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResourceLoader load failed caused by ");
        sb.append(it.getMessage());
        sb.append(", using defaultResId");
        ALog.d("CommonGeckoUtils", StringBuilderCache.release(sb));
        int i = aLambdaS57S0201000_2.i2;
        if (i != -1) {
            View view = (View) aLambdaS57S0201000_2.l1;
            if (view instanceof ISmartImageView) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(i);
                lightenImageRequestBuilderLoad.into((ISmartImageView) ((View) aLambdaS57S0201000_2.l1));
                lightenImageRequestBuilderLoad.display((DummyImageDisplayListener) aLambdaS57S0201000_2.l0);
            } else if (view instanceof ImageView) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(i);
                lightenImageRequestBuilderLoad2.intoImageView((ImageView) ((View) aLambdaS57S0201000_2.l1));
                lightenImageRequestBuilderLoad2.display((DummyImageDisplayListener) aLambdaS57S0201000_2.l0);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS57S0201000_2 aLambdaS57S0201000_2, Object obj) {
        String strLJFF;
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null) {
            CrashlyticsWrapper.log(baseResponse.toString());
            if (baseResponse.error_code == 0) {
                ((NoticeSubscribeStruct) aLambdaS57S0201000_2.l0).LIZJ(aLambdaS57S0201000_2.i2);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C1243104mw) aLambdaS57S0201000_2.l1).itemView, R.id._3h4_res_0x7f0abf9d);
                if (((NoticeSubscribeStruct) aLambdaS57S0201000_2.l0).LIZIZ() == 1) {
                    AhaUtil.Companion.getClass();
                    strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f110b84);
                } else {
                    AhaUtil.Companion.getClass();
                    strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f110b85);
                }
                textView.setText(strLJFF);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS57S0201000_2 aLambdaS57S0201000_2, Object obj) {
        String str = (String) obj;
        if (str.equals("disable_choose")) {
            ((C1386405Nz) aLambdaS57S0201000_2.l0).c.setVisibility(8);
            if (((C1386405Nz) aLambdaS57S0201000_2.l0).c.isChecked()) {
                ((C1386405Nz) aLambdaS57S0201000_2.l0).d.setVisibility(0);
            } else {
                ((C1386405Nz) aLambdaS57S0201000_2.l0).e.setVisibility(0);
            }
            ((C1386405Nz) aLambdaS57S0201000_2.l0).a.setClickable(false);
        } else {
            ((C1386405Nz) aLambdaS57S0201000_2.l0).c.setChecked(Intrinsics.areEqual(((C1386305Ny) aLambdaS57S0201000_2.l1).a.get(aLambdaS57S0201000_2.i2), str));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS57S0201000_2 aLambdaS57S0201000_2, Object obj) {
        String str;
        boolean z;
        boolean z2;
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null) {
            ((NoticeMuteSettingDialog) aLambdaS57S0201000_2.l1).isDndLoading = false;
            CrashlyticsWrapper.log(baseResponse.toString());
            if (baseResponse.error_code == 0) {
                NoticeMuteSettingDialog noticeMuteSettingDialog = (NoticeMuteSettingDialog) aLambdaS57S0201000_2.l1;
                int i = aLambdaS57S0201000_2.i2;
                if (i == 1) {
                    z = true;
                } else {
                    z = false;
                }
                noticeMuteSettingDialog.doNotDisturb = z;
                CommonItemView commonItemView = (CommonItemView) aLambdaS57S0201000_2.l0;
                if (i == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                commonItemView.setChecked(z2);
            }
            Pair[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("enter_from", "message");
            String str2 = ((NoticeMuteSettingDialog) aLambdaS57S0201000_2.l1).name;
            if (str2 == null) {
                str2 = "";
            }
            pairArr[1] = TuplesKt.to("account_type", str2);
            pairArr[2] = TuplesKt.to("enter_method", "click_popup");
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            pairArr[3] = TuplesKt.to(platformAbility.getLegacy().LJIIIZ(), "inner_message");
            String strLJJI = platformAbility.getLegacy().LJJI();
            if (aLambdaS57S0201000_2.i2 == 1) {
                str = "on";
            } else {
                str = "off";
            }
            pairArr[4] = TuplesKt.to(strLJJI, str);
            C1866710yZG.LJFF("chat_mute_click", MapsKt__MapsKt.mutableMapOf(pairArr));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S0201000_2(NoticeMuteSettingDialog noticeMuteSettingDialog, int i, CommonItemView commonItemView, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = noticeMuteSettingDialog;
        this.i2 = i;
        this.l0 = commonItemView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S0201000_2(NoticeSubscribeStruct noticeSubscribeStruct, int i, C1243104mw c1243104mw, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = noticeSubscribeStruct;
        this.i2 = i;
        this.l1 = c1243104mw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S0201000_2(NoticeConfigStruct noticeConfigStruct, int i, C1262004pz c1262004pz, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = noticeConfigStruct;
        this.i2 = i;
        this.l1 = c1262004pz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS57S0201000_2(C1402430mUQ c1402430mUQ, C1402430mUQ c1402430mUQ2, Function2<? super Integer, ? super Integer, Unit> function2, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1402430mUQ;
        this.l1 = c1402430mUQ2;
        this.i2 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S0201000_2(C1386405Nz c1386405Nz, C1386305Ny c1386305Ny, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c1386405Nz;
        this.l1 = c1386305Ny;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S0201000_2(C13308052p c13308052p, int i, C1052803xL c1052803xL, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c13308052p;
        this.i2 = i;
        this.l0 = c1052803xL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S0201000_2(int i, View view, DummyImageDisplayListener dummyImageDisplayListener, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l1 = view;
        this.l0 = dummyImageDisplayListener;
    }
}

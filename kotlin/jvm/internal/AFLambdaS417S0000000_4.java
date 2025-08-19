package kotlin.jvm.internal;

import X.AnonymousClass0957;
import X.AnonymousClass0967;
import X.C08YH;
import X.C08YO;
import X.C08YS;
import X.C08YX;
import X.C08ZZ;
import X.C096A;
import X.C096E;
import X.C1908780zf7;
import X.C1909050zfY;
import X.C1910320zhb;
import X.C1910330zhc;
import X.C2175508Xm;
import X.C2183308aC;
import X.C2184008aJ;
import X.C2184408aN;
import X.C2263608n9;
import X.C946603gD;
import X.C946803gF;
import X.C947103gI;
import X.C977110bQQ;
import X.C977120bQR;
import X.C977500bR3;
import X.C977510bR4;
import X.C977540bR7;
import X.C977560bR9;
import X.C977570bRA;
import X.C977580bRB;
import X.C977620bRF;
import Y.ACListenerS39S0300000_42;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS6S0300000_4;
import Y.AObserverS235S0100000_1;
import Y.AUListenerS192S0100000_4;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.commerce.base.richtext.SpanUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.dito.baseview.RoundFrameLayout;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoEvent;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.model.poi.resp.PoiDcdProductItem;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.model.poi.resp.PoiProductInfo;
import com.bytedance.locallife.poi.newdetail.widget.PoiRepeatTextureBgView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.localize.debug.LocalizeDebugFragment$showMoreDialog$1$2$1;
import com.ss.android.ugc.aweme.newdetail.component.PoiDetailShelfStatusView;
import com.ss.android.ugc.aweme.newdetail.component.PoiDetailUgcEmptyView;
import com.ss.android.ugc.aweme.newdetail.component.PoiRecommendDitoView;
import com.ss.android.ugc.aweme.newdetail.component.feed.coi.PoiCoiGridFlowFeedView;
import com.ss.android.ugc.aweme.poi.model.CollectTextConfig;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiConversationDitoModel;
import com.ss.android.ugc.aweme.poi.model.PoiConversationInfo;
import com.ss.android.ugc.aweme.poi.model.PoiImageUrlModel;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.ugc.component.PoiUgcJumpPoiRate;
import com.ss.android.ugc.aweme.poi.ugc.component.PoiUgcRateFoldedLoadMoreModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.share.socialpanel.dialog.LinkShareToThirdDialogFragment$toastCopyLinkSuccess$1$1;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.ui.ToastOpt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS3S0101001_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public class AFLambdaS417S0000000_4 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(118);
    public final int $t;

    public static AFLambdaS417S0000000_4 get$arr$(int i) {
        AFLambdaS417S0000000_4 aFLambdaS417S0000000_4 = (AFLambdaS417S0000000_4) arr$.get(i);
        if (aFLambdaS417S0000000_4 != null) {
            return aFLambdaS417S0000000_4;
        }
        arr$.compareAndSet(i, null, new AFLambdaS417S0000000_4(i));
        return (AFLambdaS417S0000000_4) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            case 48:
                return invoke$48(this, obj, obj2);
            case 49:
                return invoke$49(this, obj, obj2);
            case 50:
                return invoke$50(this, obj, obj2);
            case 51:
                return invoke$51(this, obj, obj2);
            case 52:
                return invoke$52(this, obj, obj2);
            case 53:
                return invoke$53(this, obj, obj2);
            case 54:
                return invoke$54(this, obj, obj2);
            case 55:
                return invoke$55(this, obj, obj2);
            case 56:
                return invoke$56(this, obj, obj2);
            case 57:
                return invoke$57(this, obj, obj2);
            case 58:
                return invoke$58(this, obj, obj2);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj, obj2);
            case 60:
                return invoke$60(this, obj, obj2);
            case 61:
                return invoke$61(this, obj, obj2);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj, obj2);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj, obj2);
            case 64:
                return invoke$64(this, obj, obj2);
            case 65:
                return invoke$65(this, obj, obj2);
            case 66:
                return invoke$66(this, obj, obj2);
            case 67:
                return invoke$67(this, obj, obj2);
            case 68:
                return invoke$68(this, obj, obj2);
            case 69:
                return invoke$69(this, obj, obj2);
            case 70:
                return invoke$70(this, obj, obj2);
            case 71:
                return invoke$71(this, obj, obj2);
            case 72:
                return invoke$72(this, obj, obj2);
            case 73:
                return invoke$73(this, obj, obj2);
            case 74:
                return invoke$74(this, obj, obj2);
            case 75:
                return invoke$75(this, obj, obj2);
            case 76:
                return invoke$76(this, obj, obj2);
            case 77:
                return invoke$77(this, obj, obj2);
            case 78:
                return invoke$78(this, obj, obj2);
            case 79:
                return invoke$79(this, obj, obj2);
            case 80:
                return invoke$80(this, obj, obj2);
            case 81:
                return invoke$81(this, obj, obj2);
            case 82:
                return invoke$82(this, obj, obj2);
            case 83:
                return invoke$83(this, obj, obj2);
            case 84:
                return invoke$84(this, obj, obj2);
            case 85:
                return invoke$85(this, obj, obj2);
            case 86:
                return invoke$86(this, obj, obj2);
            case 87:
                return invoke$87(this, obj, obj2);
            case 88:
                return invoke$88(this, obj, obj2);
            case 89:
                return invoke$89(this, obj, obj2);
            case 90:
                return invoke$90(this, obj, obj2);
            case 91:
                return invoke$91(this, obj, obj2);
            case 92:
                return invoke$92(this, obj, obj2);
            case 93:
                return invoke$93(this, obj, obj2);
            case 94:
                return invoke$94(this, obj, obj2);
            case 95:
                return invoke$95(this, obj, obj2);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj, obj2);
            case 97:
                return invoke$97(this, obj, obj2);
            case 98:
                return invoke$98(this, obj, obj2);
            case 99:
                return invoke$99(this, obj, obj2);
            case 100:
                return invoke$100(this, obj, obj2);
            case 101:
                return invoke$101(this, obj, obj2);
            case 102:
                return invoke$102(this, obj, obj2);
            case 103:
                return invoke$103(this, obj, obj2);
            case 104:
                return invoke$104(this, obj, obj2);
            case 105:
                return invoke$105(this, obj, obj2);
            case 106:
                return invoke$106(this, obj, obj2);
            case 107:
                return invoke$107(this, obj, obj2);
            case 108:
                return invoke$108(this, obj, obj2);
            case 109:
                return invoke$109(this, obj, obj2);
            case 110:
                return invoke$110(this, obj, obj2);
            case 111:
                return invoke$111(this, obj, obj2);
            case 112:
                return invoke$112(this, obj, obj2);
            case 113:
                return invoke$113(this, obj, obj2);
            case 114:
                return invoke$114(this, obj, obj2);
            case 115:
                return invoke$115(this, obj, obj2);
            case 116:
                return invoke$116(this, obj, obj2);
            case 117:
                return invoke$117(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS417S0000000_4(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        boolean z;
        if (((String) obj2) != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((Number) obj2).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((Number) obj2).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((Boolean) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((Boolean) obj2, "<unused var>");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        boolean z;
        if (obj2 != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        boolean z;
        if (obj2 != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        boolean z;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((Number) obj2).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        ((Number) obj).floatValue();
        ((Number) obj2).floatValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Throwable th = (Throwable) obj2;
        if (th != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        ((Number) obj).floatValue();
        ((Number) obj2).floatValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((Number) obj2).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((Number) obj2).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((Number) obj2).intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        DuxPopover duxPopover = ImSharePanelPopoverHelper.LIZJ;
        if (duxPopover != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context context = (Context) obj;
        String content = (String) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(content, "content");
        CreativeStyleToastFactory.LIZJ(context, content);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        View v = (View) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(v, "v");
        ViewParent parent = v.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(zBooleanValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Long one = (Long) obj;
        Unit two = (Unit) obj2;
        Intrinsics.checkNotNullParameter(one, "one");
        Intrinsics.checkNotNullParameter(two, "two");
        return TuplesKt.to(one, two);
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context context1 = (Context) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(context1, "context1");
        DuxToast.showText(context1, iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context context1 = (Context) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(context1, "context1");
        DuxToast.showText(context1, iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        final Context context = (Context) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new BaseDitoView<C977110bQQ>(context) { // from class: X.08YM
            @Override // com.bytedance.locallife.dito.core.BaseDitoView
            public final void LJJIL() {
                super.LJJIL();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.v.DitoSpaceView", "com_bytedance_locallife_dito_common_view_DitoSpaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        final Context context = (Context) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new BaseDitoView<C1908780zf7>(context) { // from class: X.08YJ
            @Override // com.bytedance.locallife.dito.core.BaseDitoView
            public final void LJJIL() {
                String str;
                Map map;
                super.LJJIL();
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v36);
                C1908780zf7 model = getModel();
                Object objLIZJ = null;
                if (model != null) {
                    objLIZJ = model.LIZJ();
                }
                if (!(objLIZJ instanceof Map) || (map = (Map) objLIZJ) == null || (str = (String) map.get(MiPushMessage.KEY_TITLE)) == null) {
                    str = "";
                }
                textView.setText(str);
            }

            @Override // com.bytedance.locallife.dito.core.BaseDitoView
            public final void onCreate() {
                super.onCreate();
                LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d0bd1, this);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0tx_res_0x7f0aae98), new ACListenerS42S0100000_4(this, 93));
                C1007210cCy.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.status_bar));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.v.DitoDefaultToolbar", "com_bytedance_locallife_dito_common_view_DitoDefaultToolbar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        final Context context = (Context) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new BaseDitoView<C977120bQR>(context) { // from class: X.08YV
            public boolean v;

            public final boolean getHasInit() {
                return this.v;
            }

            @Override // com.bytedance.locallife.dito.core.BaseDitoView
            public final void LJJIL() {
                List<DitoEvent> arrayList;
                DitoNode ditoNode;
                super.LJJIL();
                if (this.v) {
                    return;
                }
                this.v = true;
                C977120bQR model = getModel();
                if (model == null || (ditoNode = model.LIZIZ.LIZ) == null || (arrayList = ditoNode.getEvents()) == null) {
                    arrayList = new ArrayList<>();
                }
                Iterator<DitoEvent> it = arrayList.iterator();
                while (it.hasNext()) {
                    DitoViewModel.LIZIZ(getDitoViewModel(), it.next().getActions(), null, null, null, null, 30);
                }
            }

            public final void setHasInit(boolean z) {
                this.v = z;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.v.DitoAutoEventView", "com_bytedance_locallife_dito_common_view_DitoAutoEventView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        final Context context = (Context) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new BaseDitoView<C1908780zf7>(context) { // from class: X.08YL
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.dit.pro4.DitoEmptySpaceView", "com_bytedance_locallife_dito_provider_DitoEmptySpaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        final Context context = (Context) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        final int i = 0;
        final AttributeSet attributeSet = null;
        return new BaseDitoView<C977620bRF>(context, attributeSet, i) { // from class: X.08aH
            public int v;
            public RoundFrameLayout w;
            public final C2184508aO x;

            @Override // com.bytedance.locallife.dito.core.BaseDitoView
            public final void LJJIL() {
                super.LJJIL();
                LJJJJIZL();
            }

            @Override // com.bytedance.locallife.dito.core.BaseDitoView
            public final void LJJIZ() {
                super.LJJIZ();
                LJJJJIZL();
            }

            @Override // com.bytedance.locallife.dito.core.BaseDitoView
            public final void onCreate() {
                super.onCreate();
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                RoundFrameLayout roundFrameLayout = new RoundFrameLayout(context2, null, 6, 0);
                roundFrameLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(roundFrameLayout.getResources(), R.color.white));
                this.w = roundFrameLayout;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, C1906080zal.LIZIZ(12));
                layoutParams.setMargins(C1906080zal.LIZIZ(12), 0, C1906080zal.LIZIZ(12), 0);
                addView(roundFrameLayout, layoutParams);
            }

            public final void LJJJJIZL() {
                int iHashCode;
                C2183908aI c2183908aILIZJ;
                C2183908aI c2183908aILIZJ2;
                C2183908aI c2183908aILIZJ3;
                C977620bRF model = getModel();
                if (model != null && (c2183908aILIZJ3 = model.LIZJ()) != null && c2183908aILIZJ3.hashCode() == this.v) {
                    return;
                }
                C977620bRF model2 = getModel();
                if (model2 != null && (c2183908aILIZJ2 = model2.LIZJ()) != null) {
                    iHashCode = c2183908aILIZJ2.hashCode();
                } else {
                    iHashCode = 0;
                }
                this.v = iHashCode;
                C977620bRF model3 = getModel();
                if (model3 != null && (c2183908aILIZJ = model3.LIZJ()) != null) {
                    Integer numLIZLLL = c2183908aILIZJ.LIZLLL();
                    if (numLIZLLL != null) {
                        if (numLIZLLL.intValue() == 0) {
                            RoundFrameLayout roundFrameLayout = this.w;
                            if (roundFrameLayout != null) {
                                roundFrameLayout.setRadius(C1906080zal.LIZIZ(12), C1906080zal.LIZIZ(12), 0, 0);
                                return;
                            }
                            return;
                        }
                        if (numLIZLLL.intValue() == 1) {
                            RoundFrameLayout roundFrameLayout2 = this.w;
                            if (roundFrameLayout2 == null) {
                                return;
                            }
                            roundFrameLayout2.setRadius(0, 0, C1906080zal.LIZIZ(12), C1906080zal.LIZIZ(12));
                            return;
                        }
                    }
                    RoundFrameLayout roundFrameLayout3 = this.w;
                    if (roundFrameLayout3 == null) {
                        return;
                    }
                    roundFrameLayout3.setRadius(0, 0, 0, 0);
                }
            }

            @Override // com.bytedance.locallife.dito.core.BaseDitoView
            public final void LJJJIL(int i2) {
                super.LJJJIL(i2);
                this.x.LIZ(getDitoViewModel(), getModel());
            }

            @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.pd.groupondetail.car.CardWrapperDitoView", "com_bytedance_locallife_pdp_groupondetail_card_CardWrapperDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, attributeSet, i);
                Intrinsics.checkNotNullParameter(context, "context");
                this.x = new C2184508aO();
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        final Context context = (Context) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new BaseDitoView<C977580bRB>(context) { // from class: X.08a6
            public int v;
            public C2182808a7 w;

            @Override // com.bytedance.locallife.dito.core.BaseDitoView
            public final void LJJIL() {
                super.LJJIL();
                LJJJJIZL();
            }

            @Override // com.bytedance.locallife.dito.core.BaseDitoView
            public final void LJJIZ() {
                super.LJJIZ();
                LJJJJIZL();
            }

            public final void LJJJJIZL() {
                int iHashCode;
                C2183108aA c2183108aALIZJ;
                int iIntValue;
                C2183108aA c2183108aALIZJ2;
                C2183108aA c2183108aALIZJ3;
                C977580bRB model = getModel();
                int iIntValue2 = 0;
                if (model != null && (c2183108aALIZJ3 = model.LIZJ()) != null && c2183108aALIZJ3.hashCode() == this.v) {
                    return;
                }
                C977580bRB model2 = getModel();
                if (model2 != null && (c2183108aALIZJ2 = model2.LIZJ()) != null) {
                    iHashCode = c2183108aALIZJ2.hashCode();
                } else {
                    iHashCode = 0;
                }
                this.v = iHashCode;
                C977580bRB model3 = getModel();
                if (model3 != null && (c2183108aALIZJ = model3.LIZJ()) != null) {
                    C2182808a7 c2182808a7 = this.w;
                    if (c2182808a7 != null) {
                        c2182808a7.setVO(c2183108aALIZJ);
                    }
                    C2182808a7 c2182808a72 = this.w;
                    if (c2182808a72 != null) {
                        int iLIZIZ = C1906080zal.LIZIZ(12);
                        Integer numLIZJ = c2183108aALIZJ.LIZJ();
                        if (numLIZJ != null) {
                            iIntValue = numLIZJ.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        int iLIZIZ2 = C1906080zal.LIZIZ(Integer.valueOf(iIntValue));
                        int iLIZIZ3 = C1906080zal.LIZIZ(12);
                        Integer numLIZIZ = c2183108aALIZJ.LIZIZ();
                        if (numLIZIZ != null) {
                            iIntValue2 = numLIZIZ.intValue();
                        }
                        c2182808a72.setPadding(iLIZIZ, iLIZIZ2, iLIZIZ3, C1906080zal.LIZIZ(Integer.valueOf(iIntValue2)));
                    }
                }
            }

            @Override // com.bytedance.locallife.dito.core.BaseDitoView
            public final void onCreate() {
                super.onCreate();
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                C2182808a7 c2182808a7 = new C2182808a7(context2);
                c2182808a7.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c2182808a7.getContext().getResources(), R.color.white));
                c2182808a7.setPadding(C1906080zal.LIZIZ(12), 0, C1906080zal.LIZIZ(12), 0);
                this.w = c2182808a7;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                layoutParams.setMargins(C1906080zal.LIZIZ(12), 0, C1906080zal.LIZIZ(12), 0);
                addView(c2182808a7, layoutParams);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.pd.groupondetail.car.CardSimpleTitleDitoView", "com_bytedance_locallife_pdp_groupondetail_card_CardSimpleTitleDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new C2183308aC(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new C2184408aN(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new C2184008aJ(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context context = (Context) obj;
        C1910330zhc node = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        return new C08YH(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        return new C096E(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        return new AnonymousClass0967(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        final Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        return new BaseDitoView<C977540bR7>(context) { // from class: X.08YW
            public PoiBundle v;
            public C1908690zey w;
            public C1914320zo3 x;

            @Override // com.bytedance.locallife.dito.core.BaseDitoView
            public final void LJJIL() {
                PoiProductInfo poiProductInfoLIZJ;
                super.LJJIL();
                C977540bR7 model = getModel();
                if (model != null && (poiProductInfoLIZJ = model.LIZJ()) != null) {
                    String str = null;
                    if (poiProductInfoLIZJ.isValidStyle()) {
                        PoiBundle poiBundle = this.v;
                        if (poiBundle != null) {
                            str = poiBundle.poiId;
                        }
                        PoiDcdProductItem poiDcdProductItem = new PoiDcdProductItem(poiProductInfoLIZJ, str);
                        C1908690zey c1908690zey = this.w;
                        if (c1908690zey != null) {
                            c1908690zey.LIZ(poiDcdProductItem, this.v);
                        }
                        int[] iArrLIZIZ = C096D.LIZIZ(this.x);
                        C1908690zey c1908690zey2 = this.w;
                        if (c1908690zey2 != null) {
                            c1908690zey2.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[1], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZIZ[3], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        }
                        C1908690zey c1908690zey3 = this.w;
                        if (c1908690zey3 != null) {
                            c1908690zey3.setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C096D.LIZJ(this.x), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        }
                    }
                }
            }

            @Override // com.bytedance.locallife.dito.core.BaseDitoView
            public final void onCreate() {
                PoiBundle poiBundle;
                super.onCreate();
                boolean z = getDitoViewModel().A.get("poi_detail") instanceof PoiDetail;
                Object obj3 = getDitoViewModel().A.get("poi_bundle");
                C1914320zo3 c1914320zo3 = null;
                if (obj3 instanceof PoiBundle) {
                    poiBundle = (PoiBundle) obj3;
                } else {
                    poiBundle = null;
                }
                this.v = poiBundle;
                Object obj4 = getDitoViewModel().A.get("card_style");
                if (obj4 instanceof C1914320zo3) {
                    c1914320zo3 = (C1914320zo3) obj4;
                }
                this.x = c1914320zo3;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                this.w = new C1908690zey(context2);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                int[] iArrLIZ = C096D.LIZ(this.x);
                layoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[1], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[2], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[3], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                addView(this.w, layoutParams);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.p.poi.con.com3.PoiDetailDcdDitoView", "com_bytedance_locallife_poi_poidetail_container_component_PoiDetailDcdDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        return new C08YO(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        return new C08YS(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        final Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        final int i = 0;
        final AttributeSet attributeSet = null;
        return new BaseDitoView<C1908780zf7>(context, attributeSet, i) { // from class: X.08YK
            public final int v;

            @Override // com.bytedance.locallife.dito.core.BaseDitoView
            public final void onCreate() {
                super.onCreate();
                LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2d1b, this);
                setBackgroundColor(this.v);
            }

            @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.PoiEmptyVideoDitoView", "com_bytedance_locallife_poi_newdetail_component_PoiEmptyVideoDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, attributeSet, i);
                Intrinsics.checkNotNullParameter(context, "context");
                this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F3F3F4");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        final Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        return new BaseDitoView<C1908780zf7>(context) { // from class: X.08YN
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.locallife.dito.core.BaseDitoView
            public final void onCreate() {
                super.onCreate();
                C096Q.LIZIZ(this);
                MutableLiveData mutableLiveDataLJJJJZI = getDataCenter().LJJJJZI(1, "poi_detail_bottom_space_height");
                mutableLiveDataLJJJJZI.observe(this, new AObserverS235S0100000_1(this, 3));
                JSONObject jSONObject = (JSONObject) mutableLiveDataLJJJJZI.getValue();
                if (jSONObject != null) {
                    int iOptInt = jSONObject.optInt("height");
                    ViewGroup.LayoutParams layoutParams = getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = iOptInt;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.PoiBottomSpaceView", "com_bytedance_locallife_poi_newdetail_component_PoiBottomSpaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        final Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        return new BaseDitoView<C977570bRA>(context) { // from class: X.08YZ
            public LinearLayout v;

            @Override // com.bytedance.locallife.dito.core.BaseDitoView
            public final void onCreate() {
                super.onCreate();
                LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2d51, this);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qf6);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.mall_empty_view)");
                this.v = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }

            @Override // com.bytedance.locallife.dito.core.BaseDitoView
            public final void LJJIL() {
                String strLIZ;
                C780802uZ c780802uZLIZJ;
                super.LJJIL();
                C977570bRA model = getModel();
                ViewGroup.LayoutParams layoutParams = null;
                if (model == null || (c780802uZLIZJ = model.LIZJ()) == null || (strLIZ = c780802uZLIZJ.LIZ()) == null || !C028N.LIZ(strLIZ)) {
                    strLIZ = null;
                }
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._18p_res_0x7f0ab734)).setText(strLIZ);
                LinearLayout linearLayout = this.v;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mallEmptyView");
                    linearLayout = null;
                }
                LinearLayout linearLayout2 = this.v;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mallEmptyView");
                    linearLayout2 = null;
                }
                ViewGroup.LayoutParams layoutParams2 = linearLayout2.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = ScreenUtils.getScreenHeight(getContext()) - C1918330zuW.LJFF(getContext());
                    layoutParams = layoutParams2;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.p.v.ma.v.PoiMallEmptyDitoView", "com_bytedance_locallife_poi_view_mall_view_PoiMallEmptyDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        final Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        return new BaseDitoView<C977560bR9>(context) { // from class: X.08aE
            public DuxTextView v;

            @Override // com.bytedance.locallife.dito.core.BaseDitoView
            public final void onCreate() {
                super.onCreate();
                LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2d53, this);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2yv_res_0x7f0abbf4);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.tv_poi_mall_shops_title)");
                this.v = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }

            @Override // com.bytedance.locallife.dito.core.BaseDitoView
            public final void LJJIL() {
                String strLIZ;
                String strLIZ2;
                boolean z;
                C781002ub c781002ubLIZJ;
                C781002ub c781002ubLIZJ2;
                super.LJJIL();
                C977560bR9 model = getModel();
                DuxTextView duxTextView = null;
                if (model != null && (c781002ubLIZJ2 = model.LIZJ()) != null) {
                    strLIZ = c781002ubLIZJ2.LIZ();
                } else {
                    strLIZ = null;
                }
                if (C028N.LIZ(strLIZ)) {
                    DuxTextView duxTextView2 = this.v;
                    if (duxTextView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_shops_title");
                        duxTextView2 = null;
                    }
                    C977560bR9 model2 = getModel();
                    if (model2 != null && (c781002ubLIZJ = model2.LIZJ()) != null) {
                        strLIZ2 = c781002ubLIZJ.LIZ();
                    } else {
                        strLIZ2 = null;
                    }
                    duxTextView2.setText(strLIZ2);
                    DuxTextView duxTextView3 = this.v;
                    if (duxTextView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_shops_title");
                        duxTextView3 = null;
                    }
                    TextPaint paint = duxTextView3.getPaint();
                    if (Build.VERSION.SDK_INT >= 28 && paint != null) {
                        Typeface typeface = paint.getTypeface();
                        Typeface typeface2 = paint.getTypeface();
                        if (typeface2 != null && typeface2.getStyle() == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        paint.setTypeface(Typeface.create(typeface, 550, z));
                    }
                    DuxTextView duxTextView4 = this.v;
                    if (duxTextView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tv_poi_mall_shops_title");
                    } else {
                        duxTextView = duxTextView4;
                    }
                    C09FK.LIZ(duxTextView, 15.0f);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.p.v.ma.v.PoiMallTitleView", "com_bytedance_locallife_poi_view_mall_view_PoiMallTitleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        final Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        final int i = 0;
        final AttributeSet attributeSet = null;
        return new BaseDitoView<C1909050zfY>(context, attributeSet, i) { // from class: X.08YQ
            public View v;
            public final int w;

            @Override // com.bytedance.locallife.dito.core.BaseDitoView
            public final void LJJIL() {
                int iIntValue;
                View view;
                ViewGroup.LayoutParams layoutParams;
                C2176108Xs c2176108XsLIZJ;
                Integer numLIZ;
                super.LJJIL();
                C1909050zfY model = getModel();
                if (model != null && (c2176108XsLIZJ = model.LIZJ()) != null && (numLIZ = c2176108XsLIZJ.LIZ()) != null) {
                    iIntValue = numLIZ.intValue();
                } else {
                    iIntValue = 24;
                }
                int iDip2Px = (int) UIUtils.dip2Px(getContext(), iIntValue);
                if (iDip2Px != this.w && (view = this.v) != null && (layoutParams = view.getLayoutParams()) != null) {
                    layoutParams.height = iDip2Px;
                    View view2 = this.v;
                    if (view2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                    }
                }
            }

            @Override // com.bytedance.locallife.dito.core.BaseDitoView
            public final void onCreate() {
                C1018920cVr c1018920cVr;
                super.onCreate();
                Object obj3 = getDitoViewModel().A.get("inflater_manager");
                View viewLIZ = null;
                if ((obj3 instanceof C1018920cVr) && (c1018920cVr = (C1018920cVr) obj3) != null) {
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "context");
                    viewLIZ = c1018920cVr.LIZ(context2, R.layout.__res_0x7f0d2d1d, this);
                }
                this.v = viewLIZ;
                if (viewLIZ != null) {
                    addView(viewLIZ);
                    ViewGroup.LayoutParams layoutParams = viewLIZ.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = this.w;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, layoutParams);
                    }
                }
            }

            @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.p.dit.p.com3.TransparentPlaceHolderDitoView", "com_bytedance_locallife_poi_dito_poi_component_TransparentPlaceHolderDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, attributeSet, i);
                Intrinsics.checkNotNullParameter(context, "context");
                this.w = (int) UIUtils.dip2Px(context, 24.0f);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        final Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        return new BaseDitoView<C977500bR3>(context) { // from class: X.08YR
            public C1914320zo3 v;
            public RadiusLayout w;
            public TextView x;

            @Override // com.bytedance.locallife.dito.core.BaseDitoView
            public final void LJJIL() throws Resources.NotFoundException {
                String string;
                C2176408Xv c2176408XvLIZJ;
                super.LJJIL();
                TextView textView = this.x;
                if (textView != null) {
                    C977500bR3 model = getModel();
                    if (model == null || (c2176408XvLIZJ = model.LIZJ()) == null || (string = c2176408XvLIZJ.LIZ()) == null) {
                        string = getContext().getResources().getString(R.string.__res_0x7f116a9b);
                    }
                    textView.setText(string);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x00c9  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0118  */
            @Override // com.bytedance.locallife.dito.core.BaseDitoView
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onCreate() {
                /*
                    Method dump skipped, instructions count: 295
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C08YR.onCreate():void");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.PoiDetailGridVideoTitleView", "com_bytedance_locallife_poi_newdetail_component_PoiDetailGridVideoTitleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        return new C08YX(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        final Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        return new BaseDitoView<C977510bR4>(context) { // from class: X.08h7
            public DuxTextView v;
            public C1914320zo3 w;
            public C2226608hB x;

            @Override // com.bytedance.locallife.dito.core.BaseDitoView
            public final void LJJIL() {
                C2226108h6 c2226108h6LIZJ;
                super.LJJIL();
                DuxTextView duxTextView = this.v;
                String strLIZ = null;
                if (duxTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dividerDesc");
                    duxTextView = null;
                }
                C977510bR4 model = getModel();
                if (model != null && (c2226108h6LIZJ = model.LIZJ()) != null) {
                    strLIZ = c2226108h6LIZJ.LIZ();
                }
                duxTextView.setText(strLIZ);
            }

            @Override // com.bytedance.locallife.dito.core.BaseDitoView
            public final void onCreate() throws Throwable {
                C1914320zo3 c1914320zo3;
                C2226608hB c2226608hB;
                String strLIZ;
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                C1IWK c1iwk;
                C2250808l5 c2250808l5;
                PoiImageUrlModel poiImageUrlModelLIZ;
                C1914440zoF c1914440zoF;
                PoiImageUrlModel poiImageUrlModelLIZ2;
                C1914440zoF c1914440zoF2;
                boolean z;
                super.onCreate();
                Object obj3 = getDitoViewModel().A.get("card_style");
                List<String> urlList = null;
                if (obj3 instanceof C1914320zo3) {
                    c1914320zo3 = (C1914320zo3) obj3;
                } else {
                    c1914320zo3 = null;
                }
                this.w = c1914320zo3;
                Object obj4 = getDitoViewModel().A.get("skin_style");
                if (obj4 instanceof C2226608hB) {
                    c2226608hB = (C2226608hB) obj4;
                } else {
                    c2226608hB = null;
                }
                this.x = c2226608hB;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2d1c, this, false);
                C1910330zhc c1910330zhc = (C1910330zhc) ((LinkedHashMap) getDitoViewModel().p).get("poi_detail_coi_double_loop");
                if (c1910330zhc == null || c1910330zhc.LIZ == null) {
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                        try {
                            float fLIZJ = C096D.LIZJ(this.w);
                            C2226608hB c2226608hB2 = this.x;
                            if (c2226608hB2 != null && (c1iwk = c2226608hB2.LIZJ) != null) {
                                strLIZ = c1iwk.LIZ();
                            } else {
                                strLIZ = null;
                            }
                            if (TextUtils.isEmpty(strLIZ)) {
                                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060226);
                            } else {
                                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ);
                            }
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(C835750Wji.LIZ(new ALambdaS3S0101001_37(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, this, fLIZJ, 0)));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.lo.p.new1.com3.f.coi2.PoiCoiHeaderView", "oc", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.f___res_0x7f0a2cb9);
                DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                Intrinsics.checkNotNullExpressionValue(duxTextView, "this");
                if (Build.VERSION.SDK_INT >= 28) {
                    TextPaint paint = duxTextView.getPaint();
                    Typeface typeface = duxTextView.getPaint().getTypeface();
                    Typeface typeface2 = duxTextView.getPaint().getTypeface();
                    if (typeface2 != null && typeface2.getStyle() == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    paint.setTypeface(Typeface.create(typeface, 550, z));
                }
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "view.findViewById<DuxTex…F_TITLE_WEIGHT)\n        }");
                this.v = duxTextView;
                PoiRepeatTextureBgView poiRepeatTextureBgView = (PoiRepeatTextureBgView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0fc_res_0x7f0aac3c);
                C2226608hB c2226608hB3 = this.x;
                if (c2226608hB3 != null) {
                    c2250808l5 = c2226608hB3.LJFF;
                } else {
                    c2250808l5 = null;
                }
                poiRepeatTextureBgView.setManager(c2250808l5);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fuh);
                SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lh__res_0x7f0a4e1b);
                C2226608hB c2226608hB4 = this.x;
                if (c2226608hB4 != null && (c1914440zoF2 = c2226608hB4.LJ) != null) {
                    poiImageUrlModelLIZ = c1914440zoF2.LIZ();
                } else {
                    poiImageUrlModelLIZ = null;
                }
                if (poiImageUrlModelLIZ != null) {
                    smartImageView.setVisibility(0);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                    ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                    layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, poiImageUrlModelLIZ.getWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, poiImageUrlModelLIZ.getHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                    ViewGroup.LayoutParams layoutParams2 = poiRepeatTextureBgView.getLayoutParams();
                    layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, poiImageUrlModelLIZ.getHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(poiRepeatTextureBgView, layoutParams2);
                    C2226608hB c2226608hB5 = this.x;
                    if (c2226608hB5 != null && (c1914440zoF = c2226608hB5.LJ) != null && (poiImageUrlModelLIZ2 = c1914440zoF.LIZ()) != null) {
                        urlList = poiImageUrlModelLIZ2.getUrlList();
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urlList));
                    lightenImageRequestBuilderLoad.with(getContext());
                    lightenImageRequestBuilderLoad.into(smartImageView);
                    lightenImageRequestBuilderLoad.display();
                } else {
                    smartImageView.setVisibility(8);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                }
                addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.f.coi2.PoiCoiHeaderView", "com_bytedance_locallife_poi_newdetail_component_feed_coi_PoiCoiHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<anonymous parameter 1>");
        return new C096A(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context context = (Context) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(context, "context");
        CreativeStyleToastFactory.LJ(context, iIntValue, CreativeStyleToastFactory.ToastScene.PUBLISH);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context c = (Context) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(c, "c");
        DuxToast.showText(c, iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context c = (Context) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(c, "c");
        DuxToast.showText(c, iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        if (zBooleanValue != zBooleanValue2) {
            return Boolean.valueOf(zBooleanValue2);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        String name = (String) obj;
        JSONObject data = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context context = (Context) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(context, "context");
        DuxToast.showText(context, iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context context = (Context) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(context, "context");
        DuxToast.showText(context, iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context context = (Context) obj2;
        Intrinsics.checkNotNullParameter((QModel) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(context, "context");
        return ResourcesCompat.getDrawable(context.getResources(), R.drawable.__res_0x7f082dc4, context.getTheme());
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        TextPaint paint;
        TextView textView = (TextView) obj;
        String str = (String) obj2;
        int iMeasureText = 0;
        if (str != null && str.length() != 0 && textView != null && (paint = textView.getPaint()) != null) {
            iMeasureText = (int) paint.measureText(str);
        }
        return Integer.valueOf(iMeasureText);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        TextPaint paint;
        TextView textView = (TextView) obj;
        String str = (String) obj2;
        int iMeasureText = 0;
        if (str != null && str.length() != 0 && textView != null && (paint = textView.getPaint()) != null) {
            iMeasureText = (int) paint.measureText(str);
        }
        return Integer.valueOf(iMeasureText);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Dialog dialog = (Dialog) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter((View) obj2, "<unused var>");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context c = (Context) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(c, "c");
        DuxToast.showText(c, iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new PoiDetailUgcEmptyView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new PoiDetailShelfStatusView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        final Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView<C946803gF>(context) { // from class: X.08h3
            public DmtTextView v;
            public C1909420zg9 w;
            public C2226408h9 x;

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            public final void LJJJJI() {
                C2226008h5 c2226008h5LIZJ;
                super.LJJJJI();
                DmtTextView dmtTextView = this.v;
                String strLIZ = null;
                if (dmtTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dividerDesc");
                    dmtTextView = null;
                }
                C946803gF model = getModel();
                if (model != null && (c2226008h5LIZJ = model.LIZJ()) != null) {
                    strLIZ = c2226008h5LIZJ.LIZ();
                }
                dmtTextView.setText(strLIZ);
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            public final void onCreate() throws Throwable {
                C1909420zg9 c1909420zg9;
                C2226408h9 c2226408h9;
                String strLIZ;
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                C1IWJ c1iwj;
                C2250708l4 c2250708l4;
                UrlModel urlModelLIZ;
                C269120AZv c269120AZv;
                C269120AZv c269120AZv2;
                boolean z;
                super.onCreate();
                Object obj3 = getDitoViewModel().z.get("card_style");
                UrlModel urlModelLIZ2 = null;
                if (obj3 instanceof C1909420zg9) {
                    c1909420zg9 = (C1909420zg9) obj3;
                } else {
                    c1909420zg9 = null;
                }
                this.w = c1909420zg9;
                Object obj4 = getDitoViewModel().z.get("skin_style");
                if (obj4 instanceof C2226408h9) {
                    c2226408h9 = (C2226408h9) obj4;
                } else {
                    c2226408h9 = null;
                }
                this.x = c2226408h9;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d28cc, this, false);
                C1910320zhb c1910320zhb = (C1910320zhb) ((LinkedHashMap) getDitoViewModel().q).get("poi_detail_coi_double_loop");
                if (c1910320zhb == null || c1910320zhb.LIZ == null) {
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                        try {
                            float fLIZJ = C095L.LIZJ(this.w);
                            C2226408h9 c2226408h92 = this.x;
                            if (c2226408h92 != null && (c1iwj = c2226408h92.LIZJ) != null) {
                                strLIZ = c1iwj.LIZ();
                            } else {
                                strLIZ = null;
                            }
                            if (TextUtils.isEmpty(strLIZ)) {
                                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060226);
                            } else {
                                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ);
                            }
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(DrawableDslKt.shapeDrawable(new ALambdaS3S0101001_37(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, this, fLIZJ, 1)));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.new1.com3.f.coi2.PoiCoiHeaderView", "oc", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.f___res_0x7f0a2cb9);
                DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                Intrinsics.checkNotNull(dmtTextView);
                if (Build.VERSION.SDK_INT >= 28) {
                    TextPaint paint = dmtTextView.getPaint();
                    Typeface typeface = dmtTextView.getPaint().getTypeface();
                    Typeface typeface2 = dmtTextView.getPaint().getTypeface();
                    if (typeface2 != null && typeface2.getStyle() == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    paint.setTypeface(Typeface.create(typeface, 550, z));
                }
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
                this.v = dmtTextView;
                com.ss.android.ugc.aweme.newdetail.widget.PoiRepeatTextureBgView poiRepeatTextureBgView = (com.ss.android.ugc.aweme.newdetail.widget.PoiRepeatTextureBgView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0fc_res_0x7f0aac3c);
                C2226408h9 c2226408h93 = this.x;
                if (c2226408h93 != null) {
                    c2250708l4 = c2226408h93.LJFF;
                } else {
                    c2250708l4 = null;
                }
                poiRepeatTextureBgView.setManager(c2250708l4);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fuh);
                SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lh__res_0x7f0a4e1b);
                C2226408h9 c2226408h94 = this.x;
                if (c2226408h94 != null && (c269120AZv2 = c2226408h94.LJ) != null) {
                    urlModelLIZ = c269120AZv2.LIZ();
                } else {
                    urlModelLIZ = null;
                }
                if (urlModelLIZ != null) {
                    smartImageView.setVisibility(0);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                    ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                    layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, urlModelLIZ.getWidth().floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, urlModelLIZ.getHeight().floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                    ViewGroup.LayoutParams layoutParams2 = poiRepeatTextureBgView.getLayoutParams();
                    layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, urlModelLIZ.getHeight().floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(poiRepeatTextureBgView, layoutParams2);
                    C2226408h9 c2226408h95 = this.x;
                    if (c2226408h95 != null && (c269120AZv = c2226408h95.LJ) != null) {
                        urlModelLIZ2 = c269120AZv.LIZ();
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModelLIZ2));
                    lightenImageRequestBuilderLoad.with(getContext());
                    lightenImageRequestBuilderLoad.into(smartImageView);
                    lightenImageRequestBuilderLoad.display();
                } else {
                    smartImageView.setVisibility(8);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                }
                addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.coi2.PoiCoiHeaderView", "com_ss_android_ugc_aweme_newdetail_component_feed_coi_PoiCoiHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new PoiCoiGridFlowFeedView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new C08ZZ(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new C08ZZ(context);
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        final com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel) obj;
        final C1910320zhb node = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(node, "node");
        return new BaseDitoModel<Aweme>(viewModel, node) { // from class: X.08nB
            @Override // com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel
            public final void LJIIIIZZ(int i) {
                this.LIZ.g.LJLZ().setValue(new Pair<>(Integer.valueOf(i), 6));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, node);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(node, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        final Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        final int i = 0;
        final AttributeSet attributeSet = null;
        return new com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView<C946603gD>(context, attributeSet, i) { // from class: X.08Xq
            public View v;
            public final int w;

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            public final void LJJJJI() {
                int iIntValue;
                View view;
                ViewGroup.LayoutParams layoutParams;
                C2176008Xr c2176008XrLIZJ;
                Integer numLIZ;
                super.LJJJJI();
                C946603gD model = getModel();
                if (model != null && (c2176008XrLIZJ = model.LIZJ()) != null && (numLIZ = c2176008XrLIZJ.LIZ()) != null) {
                    iIntValue = numLIZ.intValue();
                } else {
                    iIntValue = 24;
                }
                int iDip2Px = (int) UIUtils.dip2Px(getContext(), iIntValue);
                if (iDip2Px != this.w && (view = this.v) != null && (layoutParams = view.getLayoutParams()) != null) {
                    layoutParams.height = iDip2Px;
                    View view2 = this.v;
                    if (view2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                    }
                }
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            public final void onCreate() {
                C1299540joT c1299540joT;
                super.onCreate();
                Object obj3 = getDitoViewModel().z.get("inflater_manager");
                View viewLIZ = null;
                if ((obj3 instanceof C1299540joT) && (c1299540joT = (C1299540joT) obj3) != null) {
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    viewLIZ = c1299540joT.LIZ(context2, R.layout.__res_0x7f0d28d2, this);
                }
                this.v = viewLIZ;
                if (viewLIZ != null) {
                    addView(viewLIZ);
                    ViewGroup.LayoutParams layoutParams = viewLIZ.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = this.w;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, layoutParams);
                    }
                }
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dit.p.com3.TransparentPlaceHolderDitoView", "com_ss_android_ugc_aweme_dito_poi_component_TransparentPlaceHolderDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, attributeSet, i);
                Intrinsics.checkNotNullParameter(context, "context");
                this.w = (int) UIUtils.dip2Px(context, 24.0f);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Dialog dialog = (Dialog) obj;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter((View) obj2, "<unused var>");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        final Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        final int i = 0;
        final AttributeSet attributeSet = null;
        return new com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView<C2263608n9>(context, attributeSet, i) { // from class: X.095H
            public boolean A;
            public PoiBundle v;
            public com.ss.android.ugc.aweme.poi.model.PoiDetail w;
            public C1909420zg9 x;
            public int y;
            public C095I z;

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            public final void LJJJJI() throws Resources.NotFoundException {
                super.LJJJJI();
                if (this.A) {
                    this.A = false;
                    LJJJJZI();
                }
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            public final void onDestroy() {
                super.onDestroy();
                EventBus.getDefault().unregister(this);
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            public final void onCreate() {
                PoiBundle poiBundle;
                com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail;
                C1909420zg9 c1909420zg9;
                C1299540joT c1299540joT;
                C095M c095m;
                super.onCreate();
                EventBus.getDefault().register(this);
                Object obj3 = getDitoViewModel().z.get("poi_bundle");
                if (obj3 instanceof PoiBundle) {
                    poiBundle = (PoiBundle) obj3;
                } else {
                    poiBundle = null;
                }
                this.v = poiBundle;
                Object obj4 = getDitoViewModel().z.get("poi_detail");
                if (obj4 instanceof com.ss.android.ugc.aweme.poi.model.PoiDetail) {
                    poiDetail = (com.ss.android.ugc.aweme.poi.model.PoiDetail) obj4;
                } else {
                    poiDetail = null;
                }
                this.w = poiDetail;
                Object obj5 = getDitoViewModel().z.get("card_style");
                if (obj5 instanceof C1909420zg9) {
                    c1909420zg9 = (C1909420zg9) obj5;
                } else {
                    c1909420zg9 = null;
                }
                this.x = c1909420zg9;
                Object obj6 = getDitoViewModel().z.get("inflater_manager");
                if (obj6 instanceof C1299540joT) {
                    c1299540joT = (C1299540joT) obj6;
                } else {
                    c1299540joT = null;
                }
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                C095I c095i = new C095I(context2, c1299540joT);
                c095i.setViewModel(getDitoViewModel());
                Object obj7 = getDitoViewModel().z.get("ability_provider");
                if ((obj7 instanceof C095M) && (c095m = (C095M) obj7) != null) {
                    c095m.LIZIZ();
                }
                c095i.setEtKit(null);
                this.z = c095i;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                int[] iArrLIZ = C095L.LIZ(this.x);
                layoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[1], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[2], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iArrLIZ[3], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                C095I c095i2 = this.z;
                if (c095i2 != null) {
                    c095i2.setCardPadding(C095L.LIZIZ(this.x));
                }
                C095I c095i3 = this.z;
                if (c095i3 != null) {
                    c095i3.setRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C095L.LIZJ(this.x), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                C095I c095i4 = this.z;
                if (c095i4 != null) {
                    c095i4.setVisibility(8);
                }
                addView(this.z, layoutParams);
            }

            public final void LJJJJZI() throws Resources.NotFoundException {
                PoiConversationDitoModel poiConversationDitoModelLIZJ;
                final C095I c095i;
                String guideComponentTitle;
                boolean z;
                RemoteImageView remoteImageView;
                RemoteImageView remoteImageView2;
                RemoteImageView remoteImageView3;
                RemoteImageView remoteImageView4;
                RemoteImageView remoteImageView5;
                String poiId;
                String cityCode;
                String str;
                PoiStruct poiStruct;
                String backendType;
                RemoteImageView remoteImageView6;
                CollectTextConfig collectTextConfig;
                C2263608n9 model = getModel();
                if (model != null && (poiConversationDitoModelLIZJ = model.LIZJ()) != null && (c095i = this.z) != null) {
                    final PoiBundle poiBundle = this.v;
                    final com.ss.android.ugc.aweme.poi.model.PoiDetail poiDetail = this.w;
                    List<PoiConversationInfo> conversationInfos = poiConversationDitoModelLIZJ.getConversationInfos();
                    int i2 = this.y;
                    if (conversationInfos != null) {
                        c095i.setVisibility(4);
                        String str2 = null;
                        if (poiDetail != null && (collectTextConfig = poiDetail.collectTextConfig) != null) {
                            guideComponentTitle = collectTextConfig.getGuideComponentTitle();
                        } else {
                            guideComponentTitle = null;
                        }
                        if (guideComponentTitle != null && guideComponentTitle.length() != 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (!z) {
                            DmtTextView dmtTextView = c095i.e;
                            if (dmtTextView != null) {
                                dmtTextView.setText(guideComponentTitle);
                            }
                            DmtTextView dmtTextView2 = c095i.e;
                            if (dmtTextView2 != null) {
                                C1111404Gf.LIZ(dmtTextView2, 12.0f);
                            }
                        } else {
                            String string = c095i.getResources().getString(R.string.__res_0x7f116908);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            if (i2 == 0) {
                                DmtTextView dmtTextView3 = c095i.e;
                                if (dmtTextView3 != null) {
                                    dmtTextView3.setText(string);
                                }
                                DmtTextView dmtTextView4 = c095i.e;
                                if (dmtTextView4 != null) {
                                    C1111404Gf.LIZ(dmtTextView4, 12.0f);
                                }
                            } else {
                                String strLIZ = C1HGI.LIZ(i2);
                                String string2 = c095i.getResources().getString(R.string.__res_0x7f116906);
                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                String string3 = c095i.getResources().getString(R.string.__res_0x7f116907);
                                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                if (AnonymousClass0979.LIZ()) {
                                    SpanUtils spanUtilsWith = SpanUtils.with(c095i.e);
                                    spanUtilsWith.append(string2);
                                    float f = 12;
                                    spanUtilsWith.LJIIIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f) * f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                    spanUtilsWith.LJIIJ = false;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(' ');
                                    sb.append(strLIZ);
                                    sb.append(' ');
                                    spanUtilsWith.append(StringBuilderCache.release(sb));
                                    spanUtilsWith.LJIIIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                    spanUtilsWith.LJIIJ = false;
                                    spanUtilsWith.append(string3);
                                    spanUtilsWith.LJIIIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                    spanUtilsWith.LJIIJ = false;
                                    spanUtilsWith.create();
                                } else {
                                    SpanUtils spanUtilsWith2 = SpanUtils.with(c095i.e);
                                    spanUtilsWith2.append(string2);
                                    spanUtilsWith2.LJIIIZ = (int) UIUtils.sp2px(c095i.getContext(), 12.0f);
                                    spanUtilsWith2.LJIIJ = false;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(' ');
                                    sb2.append(strLIZ);
                                    sb2.append(' ');
                                    spanUtilsWith2.append(StringBuilderCache.release(sb2));
                                    spanUtilsWith2.LJIIIZ = (int) UIUtils.sp2px(c095i.getContext(), 15.0f);
                                    spanUtilsWith2.LJIIJ = false;
                                    spanUtilsWith2.append(string3);
                                    spanUtilsWith2.LJIIIZ = (int) UIUtils.sp2px(c095i.getContext(), 12.0f);
                                    spanUtilsWith2.LJIIJ = false;
                                    spanUtilsWith2.create();
                                }
                            }
                        }
                        View view = c095i.d;
                        if (view != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.poi.ui.detail.component.PoiExpCollectShareLayout$bindData$1
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    ViewEventTracker.onViewClick(view2);
                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                        LIZ(this, view2);
                                    } else {
                                        OperateMonitor.onClick(view2, PoiExpCollectShareLayout$bindData$1.class.getName());
                                        LIZ(this, view2);
                                    }
                                }

                                /* JADX WARN: Removed duplicated region for block: B:44:0x00f6  */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public static void LIZ(com.ss.android.ugc.aweme.poi.ui.detail.component.PoiExpCollectShareLayout$bindData$1 r15, android.view.View r16) {
                                    /*
                                        Method dump skipped, instructions count: 414
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.ui.detail.component.PoiExpCollectShareLayout$bindData$1.LIZ(com.ss.android.ugc.aweme.poi.ui.detail.component.PoiExpCollectShareLayout$bindData$1, android.view.View):void");
                                }
                            });
                        }
                        View view2 = c095i.f;
                        if (view2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS6S0300000_4(c095i, poiBundle, poiDetail, 73));
                        }
                        if (conversationInfos.size() == 1) {
                            View view3 = c095i.h;
                            if (view3 != null) {
                                view3.setVisibility(0);
                            }
                            View view4 = c095i.h;
                            if (view4 != null) {
                                remoteImageView6 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.iq9);
                            } else {
                                remoteImageView6 = null;
                            }
                            FrescoHelper.bindImage(remoteImageView6, conversationInfos.get(0).getAvatarUrl());
                        } else if (conversationInfos.size() == 2) {
                            View view5 = c095i.i;
                            if (view5 != null) {
                                view5.setVisibility(0);
                            }
                            View view6 = c095i.i;
                            if (view6 != null) {
                                remoteImageView4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.iq_);
                            } else {
                                remoteImageView4 = null;
                            }
                            View view7 = c095i.i;
                            if (view7 != null) {
                                remoteImageView5 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.xjz);
                            } else {
                                remoteImageView5 = null;
                            }
                            FrescoHelper.bindImage(remoteImageView4, conversationInfos.get(0).getAvatarUrl());
                            FrescoHelper.bindImage(remoteImageView5, conversationInfos.get(1).getAvatarUrl());
                        } else if (conversationInfos.size() >= 3) {
                            View view8 = c095i.j;
                            if (view8 != null) {
                                view8.setVisibility(0);
                            }
                            View view9 = c095i.j;
                            if (view9 != null) {
                                remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.iq__res_0x7f0a3c3a);
                            } else {
                                remoteImageView = null;
                            }
                            View view10 = c095i.j;
                            if (view10 != null) {
                                remoteImageView2 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.xjy);
                            } else {
                                remoteImageView2 = null;
                            }
                            View view11 = c095i.j;
                            if (view11 != null) {
                                remoteImageView3 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id._0gw_res_0x7f0aac7c);
                            } else {
                                remoteImageView3 = null;
                            }
                            FrescoHelper.bindImage(remoteImageView, conversationInfos.get(0).getAvatarUrl());
                            FrescoHelper.bindImage(remoteImageView2, conversationInfos.get(1).getAvatarUrl());
                            FrescoHelper.bindImage(remoteImageView3, conversationInfos.get(2).getAvatarUrl());
                        }
                        ACListenerS39S0300000_42 aCListenerS39S0300000_42 = new ACListenerS39S0300000_42(c095i, poiBundle, poiDetail, 5);
                        View view12 = c095i.g;
                        if (view12 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view12, aCListenerS39S0300000_42);
                        }
                        View view13 = c095i.k;
                        if (view13 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view13, aCListenerS39S0300000_42);
                        }
                        TimonTransmit.android_view_View_post(c095i, new Runnable() { // from class: X.07ii
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C095I c095i2 = c095i;
                                if (c095i2.n == 0) {
                                    c095i2.n = c095i2.getHeight();
                                }
                                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, c095i.n);
                                valueAnimatorOfInt.setDuration(300L);
                                valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(c095i, 150));
                                valueAnimatorOfInt.start();
                                c095i.setVisibility(0);
                            }
                        });
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("type", "card");
                        String str3 = "";
                        if (poiDetail == null || (poiId = poiDetail.getPoiId()) == null) {
                            poiId = "";
                        }
                        eventMapBuilderNewBuilder.appendParam("poi_id", poiId);
                        if (poiDetail != null && (backendType = poiDetail.getBackendType()) != null) {
                            str3 = backendType;
                        }
                        eventMapBuilderNewBuilder.appendParam("poi_backend_type", str3);
                        if (poiDetail != null && (poiStruct = poiDetail.poiStruct) != null) {
                            cityCode = poiStruct.getCityCode();
                        } else {
                            cityCode = null;
                        }
                        if (C160M.LIZJ(cityCode)) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str);
                        if (poiBundle != null) {
                            str2 = poiBundle.from;
                        }
                        eventMapBuilderNewBuilder.appendParam("poi_enter_page", str2);
                        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                        C1002310c54.LIZJ("share_alert_show", mapBuilder);
                    }
                }
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onEvent(C20744015zf event) throws Resources.NotFoundException {
                String str;
                C095I c095i;
                Intrinsics.checkNotNullParameter(event, "event");
                PoiBundle poiBundle = this.v;
                if (poiBundle == null || event.LIZ == 0 || !event.LJ) {
                    return;
                }
                PoiStruct poiStruct = event.LIZIZ;
                if (poiStruct != null) {
                    str = poiStruct.poiId;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, poiBundle.poiId) && (c095i = this.z) != null && c095i.getVisibility() == 8) {
                    this.y = event.LIZLLL;
                    LJJJJZI();
                }
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.PoiShareFriendDitoView", "com_ss_android_ugc_aweme_newdetail_component_PoiShareFriendDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, attributeSet, i);
                Intrinsics.checkNotNullParameter(context, "context");
                this.A = true;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        final com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<PoiConversationDitoModel>(viewModel, treeNode) { // from class: X.08n9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new AnonymousClass0957(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        final Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView<C947103gI>(context) { // from class: X.08Xt
            public C1909420zg9 v;
            public RadiusLayout w;
            public TextView x;

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            public final void LJJJJI() throws Resources.NotFoundException {
                String string;
                C2176308Xu c2176308XuLIZJ;
                super.LJJJJI();
                TextView textView = this.x;
                if (textView != null) {
                    C947103gI model = getModel();
                    if (model == null || (c2176308XuLIZJ = model.LIZJ()) == null || (string = c2176308XuLIZJ.LIZ()) == null) {
                        string = getContext().getResources().getString(R.string.__res_0x7f116a9b);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                    textView.setText(string);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x00c9  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0118  */
            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onCreate() {
                /*
                    Method dump skipped, instructions count: 295
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2176208Xt.onCreate():void");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.PoiDetailGridVideoTitleView", "com_ss_android_ugc_aweme_newdetail_component_PoiDetailGridVideoTitleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new PoiUgcJumpPoiRate(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new PoiRecommendDitoView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910320zhb) obj2, "<unused var>");
        return new C2175508Xm(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new PoiUgcRateFoldedLoadMoreModel(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$101(kotlin.jvm.internal.AFLambdaS417S0000000_4 r2, java.lang.Object r3, java.lang.Object r4) {
        /*
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = (com.ss.android.ugc.aweme.feed.model.Aweme) r3
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = (com.ss.android.ugc.aweme.feed.model.Aweme) r4
            r2 = 0
            if (r3 == 0) goto L35
            java.lang.String r1 = r3.getAid()
        Lb:
            if (r4 == 0) goto L33
            java.lang.String r0 = r4.getAid()
        L11:
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L31
            if (r3 == 0) goto L2f
            java.lang.String r0 = r3.getMixId()
        L1d:
            if (r4 == 0) goto L23
            java.lang.String r2 = r4.getMixId()
        L23:
            boolean r0 = android.text.TextUtils.equals(r0, r2)
            if (r0 != 0) goto L31
            r0 = 0
        L2a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L2f:
            r0 = r2
            goto L1d
        L31:
            r0 = 1
            goto L2a
        L33:
            r0 = r2
            goto L11
        L35:
            r1 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS417S0000000_4.invoke$101(kotlin.jvm.internal.AFLambdaS417S0000000_4, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Context context = (Context) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(context, "context");
        ToastOpt.LIZLLL(context, R.string.__res_0x7f111f2b, new DuxToastCenterLocation(0, 0), (LinkShareToThirdDialogFragment$toastCopyLinkSuccess$1$1) new Function2<Context, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.share.socialpanel.dialog.LinkShareToThirdDialogFragment$toastCopyLinkSuccess$1$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Context context2, Integer num) {
                num.intValue();
                Intrinsics.checkNotNullParameter(context2, "<unused var>");
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new LocalizeDebugFragment$showMoreDialog$1$2$1(null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS417S0000000_4 aFLambdaS417S0000000_4, Object obj, Object obj2) {
        Aweme aweme = (Aweme) obj;
        Context context = (Context) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (aweme != null && AwemeAdRankUtilsKt.LIZ(aweme)) {
            TextView textView = new TextView(context);
            textView.setText("广告");
            textView.setTextSize(1, 10.0f);
            textView.setTextColor(Color.argb(153, 255, 255, 255));
            textView.setBackgroundResource(R.drawable.__res_0x7f080b5b);
            return textView;
        }
        return null;
    }
}

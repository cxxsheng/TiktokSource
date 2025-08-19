package kotlin.jvm.internal;

import X.C1868950ycs;
import X.C1870960yg7;
import X.C1871700yhJ;
import X.C1871710yhK;
import X.C1871860yhZ;
import X.C1872030yhq;
import X.C1872210yi8;
import X.C1872440yiV;
import X.C1873990yl0;
import X.C1874000yl1;
import X.C1878740ysf;
import X.C1897830zNS;
import X.C1909560zgN;
import X.C2404891IyS;
import X.C2404901IyT;
import X.C470930ISa;
import X.InterfaceC1871460ygv;
import android.animation.Keyframe;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.UnderlineSpan;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.android.ecom.arch.slice.render.api.SlcLogBuilder;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.ies.ugc.aweme.evil.view.EvilTextView;
import com.bytedance.locallife.tempo2.view.span.NetworkImageSpan;
import com.bytedance.locallife.tempo2.view.span.VerticalAlignEnum;
import com.bytedance.locallife.tempo2.widget.TempoUnit;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.imagepipeline.listener.RequestListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterDetailEditScene;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes32.dex */
public class ALambdaS88S1000000_37 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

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
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS88S1000000_37(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        ControllerListener withEach = (ControllerListener) obj;
        Intrinsics.checkNotNullParameter(withEach, "$this$withEach");
        withEach.onRelease(aLambdaS88S1000000_37.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        RequestListener withEach = (RequestListener) obj;
        Intrinsics.checkNotNullParameter(withEach, "$this$withEach");
        withEach.onRequestCancellation(aLambdaS88S1000000_37.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        EvilTextView receiver = (EvilTextView) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        receiver.setText(aLambdaS88S1000000_37.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        InterfaceC1871460ygv ifShouldSetText = (InterfaceC1871460ygv) obj;
        Intrinsics.checkNotNullParameter(ifShouldSetText, "$this$ifShouldSetText");
        ifShouldSetText.setTextDecoration(aLambdaS88S1000000_37.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        InterfaceC1871460ygv ifShouldSetText = (InterfaceC1871460ygv) obj;
        Intrinsics.checkNotNullParameter(ifShouldSetText, "$this$ifShouldSetText");
        ifShouldSetText.setText(aLambdaS88S1000000_37.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        InterfaceC1871460ygv ifShouldSetText = (InterfaceC1871460ygv) obj;
        Intrinsics.checkNotNullParameter(ifShouldSetText, "$this$ifShouldSetText");
        ifShouldSetText.setFontWeight(aLambdaS88S1000000_37.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        C1909560zgN it = (C1909560zgN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZ.setTag(R.id.t_u, aLambdaS88S1000000_37.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        Keyframe receiver = (Keyframe) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        receiver.setInterpolator(C1874000yl1.LIZ(aLambdaS88S1000000_37.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        C1872030yhq receiver = (C1872030yhq) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        receiver.LIZ.LIZIZ(aLambdaS88S1000000_37.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        SlcLogBuilder slcLogBuilder = (SlcLogBuilder) obj;
        slcLogBuilder.setTag("SlcGeckoTemplateMgr");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch template success: ");
        sb.append(aLambdaS88S1000000_37.s0);
        slcLogBuilder.setMsg(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        C1871860yhZ receiver = (C1871860yhZ) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        String str = aLambdaS88S1000000_37.s0;
        if (str == null) {
            str = "";
        }
        receiver.getClass();
        receiver.LIZ = str;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        Keyframe keyframe = (Keyframe) obj;
        Intrinsics.checkNotNullParameter(keyframe, "$this$null");
        keyframe.setInterpolator(C1873990yl0.LIZ(aLambdaS88S1000000_37.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        C1871710yhK ifInlineImageData = (C1871710yhK) obj;
        Intrinsics.checkNotNullParameter(ifInlineImageData, "$this$ifInlineImageData");
        ifInlineImageData.LIZJ.LIZLLL(aLambdaS88S1000000_37.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        SlcLogBuilder slcLogBuilder = (SlcLogBuilder) obj;
        slcLogBuilder.setTag("SlcGeckoTemplateMgr");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("不能获取到channelPrefix: ");
        sb.append(aLambdaS88S1000000_37.s0);
        slcLogBuilder.setMsg(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        C1871700yhJ ifInlineTextData = (C1871700yhJ) obj;
        Intrinsics.checkNotNullParameter(ifInlineTextData, "$this$ifInlineTextData");
        String str = aLambdaS88S1000000_37.s0;
        if (str == null) {
            str = "";
        }
        ifInlineTextData.getClass();
        ifInlineTextData.LIZJ = str;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        C1897830zNS setState = (C1897830zNS) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1897830zNS.LIZ(setState, ChapterDetailEditScene.EditType.CHAPTER_ABSTRACT, null, new UIEvent(aLambdaS88S1000000_37.s0), 6);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        SlcLogBuilder slcLogBuilder = (SlcLogBuilder) obj;
        slcLogBuilder.setTag("SlcGeckoTemplateMgr");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取GeckoModel失败：");
        sb.append(aLambdaS88S1000000_37.s0);
        slcLogBuilder.setMsg(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        SlcLogBuilder slcLogBuilder = (SlcLogBuilder) obj;
        slcLogBuilder.setTag("SlcGeckoTemplateMgr");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch gecko failed:加载兜底内置包失败 ,url:");
        sb.append(aLambdaS88S1000000_37.s0);
        slcLogBuilder.setMsg(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        C1878740ysf setState = (C1878740ysf) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1878740ysf.LIZ(setState, aLambdaS88S1000000_37.s0, null, 0, false, 14);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        C1871860yhZ receiver = (C1871860yhZ) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        String str = aLambdaS88S1000000_37.s0;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1171789332) {
                if (iHashCode == -1026963764 && str.equals("underline")) {
                    receiver.LJFF = new UnderlineSpan();
                }
            } else if (str.equals("line-through")) {
                receiver.LJ = new StrikethroughSpan();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        BackgroundColorSpan backgroundColorSpan;
        C1871860yhZ receiver = (C1871860yhZ) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (aLambdaS88S1000000_37.s0 == null) {
            backgroundColorSpan = new BackgroundColorSpan(0);
        } else {
            Map<String, String> map = C2404901IyT.LIZ;
            backgroundColorSpan = new BackgroundColorSpan(C470930ISa.LIZ(C2404901IyT.LIZ(aLambdaS88S1000000_37.s0, null)));
        }
        receiver.LIZIZ = backgroundColorSpan;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        ForegroundColorSpan foregroundColorSpan;
        C1871860yhZ receiver = (C1871860yhZ) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (aLambdaS88S1000000_37.s0 == null) {
            foregroundColorSpan = new ForegroundColorSpan(ViewCompat.MEASURED_STATE_MASK);
        } else {
            Map<String, String> map = C2404901IyT.LIZ;
            foregroundColorSpan = new ForegroundColorSpan(C470930ISa.LIZ(C2404901IyT.LIZ(aLambdaS88S1000000_37.s0, null)));
        }
        receiver.LIZJ = foregroundColorSpan;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        C1871710yhK ifInlineImageData = (C1871710yhK) obj;
        Intrinsics.checkNotNullParameter(ifInlineImageData, "$this$ifInlineImageData");
        Integer numValueOf = null;
        if (Intrinsics.areEqual(aLambdaS88S1000000_37.s0, "auto")) {
            ifInlineImageData.LIZJ.b = null;
        } else {
            NetworkImageSpan networkImageSpan = ifInlineImageData.LIZJ;
            TempoUnit tempoUnitLIZIZ = C1872440yiV.LIZIZ(aLambdaS88S1000000_37.s0, AFLambdaS395S0000000_37.get$arr$(47));
            if (tempoUnitLIZIZ != null) {
                numValueOf = Integer.valueOf(C1870960yg7.LIZIZ(Double.valueOf(tempoUnitLIZIZ.LIZ)));
            }
            networkImageSpan.b = numValueOf;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        C1871710yhK ifInlineImageData = (C1871710yhK) obj;
        Intrinsics.checkNotNullParameter(ifInlineImageData, "$this$ifInlineImageData");
        Integer numValueOf = null;
        if (Intrinsics.areEqual(aLambdaS88S1000000_37.s0, "auto")) {
            ifInlineImageData.LIZJ.c = null;
        } else {
            NetworkImageSpan networkImageSpan = ifInlineImageData.LIZJ;
            TempoUnit tempoUnitLIZIZ = C1872440yiV.LIZIZ(aLambdaS88S1000000_37.s0, AFLambdaS395S0000000_37.get$arr$(47));
            if (tempoUnitLIZIZ != null) {
                numValueOf = Integer.valueOf(C1870960yg7.LIZIZ(Double.valueOf(tempoUnitLIZIZ.LIZ)));
            }
            networkImageSpan.c = numValueOf;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        VerticalAlignEnum verticalAlignEnum;
        C1871710yhK ifInlineImageData = (C1871710yhK) obj;
        Intrinsics.checkNotNullParameter(ifInlineImageData, "$this$ifInlineImageData");
        String str = aLambdaS88S1000000_37.s0;
        if (!Intrinsics.areEqual(str, "baseline") && Intrinsics.areEqual(str, "center")) {
            verticalAlignEnum = VerticalAlignEnum.CENTER;
        } else {
            verticalAlignEnum = VerticalAlignEnum.BASELINE;
        }
        NetworkImageSpan networkImageSpan = ifInlineImageData.LIZJ;
        if (networkImageSpan.d != verticalAlignEnum) {
            networkImageSpan.getClass();
            Intrinsics.checkNotNullParameter(verticalAlignEnum, "<set-?>");
            networkImageSpan.d = verticalAlignEnum;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        C1871700yhJ ifInlineTextData = (C1871700yhJ) obj;
        Intrinsics.checkNotNullParameter(ifInlineTextData, "$this$ifInlineTextData");
        String str = aLambdaS88S1000000_37.s0;
        if (Intrinsics.areEqual(str, "line-through")) {
            ifInlineTextData.LJII = new StrikethroughSpan();
            ifInlineTextData.LJIIIIZZ = null;
        } else if (Intrinsics.areEqual(str, "underline")) {
            ifInlineTextData.LJIIIIZZ = new UnderlineSpan();
            ifInlineTextData.LJII = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        BackgroundColorSpan backgroundColorSpan;
        C1871700yhJ ifInlineTextData = (C1871700yhJ) obj;
        Intrinsics.checkNotNullParameter(ifInlineTextData, "$this$ifInlineTextData");
        String str = aLambdaS88S1000000_37.s0;
        if (str == null) {
            backgroundColorSpan = new BackgroundColorSpan(0);
        } else {
            Integer numLIZIZ = C2404891IyS.LIZIZ(str);
            if (numLIZIZ != null) {
                backgroundColorSpan = new BackgroundColorSpan(numLIZIZ.intValue());
            } else {
                backgroundColorSpan = null;
            }
        }
        ifInlineTextData.LJ = backgroundColorSpan;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        ForegroundColorSpan foregroundColorSpan;
        C1871700yhJ ifInlineTextData = (C1871700yhJ) obj;
        Intrinsics.checkNotNullParameter(ifInlineTextData, "$this$ifInlineTextData");
        String str = aLambdaS88S1000000_37.s0;
        if (str == null) {
            foregroundColorSpan = new ForegroundColorSpan(ViewCompat.MEASURED_STATE_MASK);
        } else {
            Integer numLIZIZ = C2404891IyS.LIZIZ(str);
            if (numLIZIZ != null) {
                foregroundColorSpan = new ForegroundColorSpan(numLIZIZ.intValue());
            } else {
                foregroundColorSpan = null;
            }
        }
        ifInlineTextData.LJFF = foregroundColorSpan;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getGamePromoteRankSetting error: ");
        sb.append((Throwable) obj);
        sb.append(", from: ");
        sb.append(aLambdaS88S1000000_37.s0);
        GameCPLogger.LIZIZ("GamePromoteService", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        SlcLogBuilder e = (SlcLogBuilder) obj;
        Intrinsics.checkNotNullParameter(e, "$this$e");
        e.setTag("SlcWarmUpTemplateProvider");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("不能获取到channelPrefix: ");
        sb.append(aLambdaS88S1000000_37.s0);
        e.setMsg(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        SlcLogBuilder e = (SlcLogBuilder) obj;
        Intrinsics.checkNotNullParameter(e, "$this$e");
        e.setTag("SlcWarmUpTemplateProvider");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取GeckoModel失败：");
        sb.append(aLambdaS88S1000000_37.s0);
        e.setMsg(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$12(kotlin.jvm.internal.ALambdaS88S1000000_37 r6, java.lang.Object r7) {
        /*
            com.bytedance.ies.ugc.aweme.evil.view.EvilTextView r7 = (com.bytedance.ies.ugc.aweme.evil.view.EvilTextView) r7
            java.lang.String r0 = "$receiver"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = r6.s0
            r5 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r4 = 0
            if (r0 == 0) goto L6a
            X.0iX6 r2 = com.bytedance.ies.ugc.aweme.evil.view.css.FuncStringParser.LIZIZ(r0)
            java.lang.String r3 = r2.LIZ
            if (r3 == 0) goto L53
            int r1 = r3.hashCode()
            r0 = 112845(0x1b8cd, float:1.5813E-40)
            if (r1 == r0) goto L42
            r0 = 3498292(0x356134, float:4.902151E-39)
            if (r1 == r0) goto L4b
            r0 = 1520903384(0x5aa724d8, float:2.35234156E16)
            if (r1 != r0) goto L63
            java.lang.String r0 = "linear-gradient"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L63
            X.0yjQ r1 = X.C1874560ylv.LJFF
            java.util.List<java.lang.String> r0 = r2.LIZIZ
            r1.getClass()
            X.0ylv r0 = X.C1873010yjQ.LIZ(r0)
            r7.setTextLinearGradientDrawer(r0)
        L3f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L42:
            java.lang.String r0 = "rgb"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L63
            goto L53
        L4b:
            java.lang.String r0 = "rgba"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L63
        L53:
            java.util.Map<java.lang.String, java.lang.String> r0 = X.C2404901IyT.LIZ
            java.lang.String r0 = r6.s0
            java.lang.String r0 = X.C2404901IyT.LIZ(r0, r2)
            int r0 = X.C470930ISa.LIZ(r0)
            r7.setTextColor(r0)
            goto L3f
        L63:
            r7.setTextLinearGradientDrawer(r4)
            r7.setTextColor(r5)
            goto L3f
        L6a:
            r7.setTextLinearGradientDrawer(r4)
            r7.setTextColor(r5)
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS88S1000000_37.invoke$12(kotlin.jvm.internal.ALambdaS88S1000000_37, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$13(kotlin.jvm.internal.ALambdaS88S1000000_37 r3, java.lang.Object r4) {
        /*
            com.bytedance.ies.ugc.aweme.evil.view.EvilTextView r4 = (com.bytedance.ies.ugc.aweme.evil.view.EvilTextView) r4
            java.lang.String r0 = "$receiver"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r3 = r3.s0
            java.lang.String r2 = "paint"
            if (r3 == 0) goto L47
            int r1 = r3.hashCode()
            r0 = -1171789332(0xffffffffba27e9ec, float:-6.4054015E-4)
            if (r1 == r0) goto L32
            r0 = -1026963764(0xffffffffc2c9c6cc, float:-100.888275)
            if (r1 != r0) goto L47
            java.lang.String r0 = "underline"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L47
            android.text.TextPaint r1 = r4.getPaint()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r0 = 8
            r1.setFlags(r0)
        L2f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L32:
            java.lang.String r0 = "line-through"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L47
            android.text.TextPaint r1 = r4.getPaint()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r0 = 16
            r1.setFlags(r0)
            goto L2f
        L47:
            android.text.TextPaint r1 = r4.getPaint()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r0 = 0
            r1.setFlags(r0)
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS88S1000000_37.invoke$13(kotlin.jvm.internal.ALambdaS88S1000000_37, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$15(kotlin.jvm.internal.ALambdaS88S1000000_37 r5, java.lang.Object r6) {
        /*
            com.bytedance.ies.ugc.aweme.evil.view.EvilTextView r6 = (com.bytedance.ies.ugc.aweme.evil.view.EvilTextView) r6
            java.lang.String r0 = "$receiver"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r3 = r5.s0
            r4 = 0
            r2 = 1
            if (r3 == 0) goto L3a
            int r1 = r3.hashCode()
            r0 = -1039745817(0xffffffffc206bce7, float:-33.684475)
            if (r1 == r0) goto L2d
            r0 = 3029637(0x2e3a85, float:4.245426E-39)
            if (r1 != r0) goto L3a
            java.lang.String r0 = "bold"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L3a
            android.graphics.Typeface r0 = android.graphics.Typeface.defaultFromStyle(r2)
        L27:
            r6.setTypeface(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2d:
            java.lang.String r0 = "normal"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L3a
            android.graphics.Typeface r0 = android.graphics.Typeface.defaultFromStyle(r4)
            goto L27
        L3a:
            java.lang.String r0 = r5.s0
            if (r0 == 0) goto L73
            java.lang.Integer r3 = kotlin.text.StringsKt.toIntOrNull(r0)
            if (r3 == 0) goto L73
            int r0 = r3.intValue()
            int r1 = r0 / 100
            if (r2 > r1) goto L66
            r0 = 9
            if (r0 < r1) goto L66
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r1 < r0) goto L66
            androidx.collection.RenamedLruCache<java.lang.Integer, android.graphics.Typeface> r0 = com.bytedance.ies.ugc.aweme.evil.cache.CacheController.LJ
            int r1 = r3.intValue()
            com.bytedance.ies.ugc.aweme.evil.widget.EvilTextWidget$setFontWeight$1$1 r0 = new com.bytedance.ies.ugc.aweme.evil.widget.EvilTextWidget$setFontWeight$1$1
            r0.<init>()
            android.graphics.Typeface r0 = X.C1870600yfX.LIZ(r1, r0)
            goto L27
        L66:
            int r1 = r3.intValue()
            r0 = 600(0x258, float:8.41E-43)
            if (r1 < r0) goto L73
            android.graphics.Typeface r0 = android.graphics.Typeface.defaultFromStyle(r2)
            goto L27
        L73:
            android.graphics.Typeface r0 = android.graphics.Typeface.defaultFromStyle(r4)
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS88S1000000_37.invoke$15(kotlin.jvm.internal.ALambdaS88S1000000_37, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        C1872030yhq receiver = (C1872030yhq) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        String str = aLambdaS88S1000000_37.s0;
        Integer numValueOf = null;
        if (str != null && str.hashCode() == 3005871 && str.equals("auto")) {
            receiver.LIZ.a = null;
        } else {
            com.bytedance.ies.ugc.aweme.evil.view.span.NetworkImageSpan networkImageSpan = receiver.LIZ;
            com.bytedance.ies.ugc.aweme.evil.widget.TempoUnit tempoUnitLIZIZ = C1872210yi8.LIZIZ(aLambdaS88S1000000_37.s0, AFLambdaS395S0000000_37.get$arr$(27));
            if (tempoUnitLIZIZ != null) {
                numValueOf = Integer.valueOf(C1868950ycs.LIZ(Double.valueOf(tempoUnitLIZIZ.LIZ)));
            }
            networkImageSpan.a = numValueOf;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS88S1000000_37 aLambdaS88S1000000_37, Object obj) {
        C1872030yhq receiver = (C1872030yhq) obj;
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        String str = aLambdaS88S1000000_37.s0;
        Integer numValueOf = null;
        if (str != null && str.hashCode() == 3005871 && str.equals("auto")) {
            receiver.LIZ.b = null;
        } else {
            com.bytedance.ies.ugc.aweme.evil.view.span.NetworkImageSpan networkImageSpan = receiver.LIZ;
            com.bytedance.ies.ugc.aweme.evil.widget.TempoUnit tempoUnitLIZIZ = C1872210yi8.LIZIZ(aLambdaS88S1000000_37.s0, AFLambdaS395S0000000_37.get$arr$(27));
            if (tempoUnitLIZIZ != null) {
                numValueOf = Integer.valueOf(C1868950ycs.LIZ(Double.valueOf(tempoUnitLIZIZ.LIZ)));
            }
            networkImageSpan.b = numValueOf;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$20(kotlin.jvm.internal.ALambdaS88S1000000_37 r4, java.lang.Object r5) {
        /*
            X.0yhZ r5 = (X.C1871860yhZ) r5
            java.lang.String r0 = "$receiver"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r3 = r4.s0
            r2 = 0
            if (r3 == 0) goto L3b
            int r1 = r3.hashCode()
            r0 = -1039745817(0xffffffffc206bce7, float:-33.684475)
            if (r1 == r0) goto L2d
            r0 = 3029637(0x2e3a85, float:4.245426E-39)
            if (r1 != r0) goto L3b
            java.lang.String r0 = "bold"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L3b
            android.text.style.StyleSpan r1 = new android.text.style.StyleSpan
            r0 = 1
            r1.<init>(r0)
        L28:
            r5.LJI = r1
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2d:
            java.lang.String r0 = "normal"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L3b
            android.text.style.StyleSpan r1 = new android.text.style.StyleSpan
            r1.<init>(r2)
            goto L28
        L3b:
            java.lang.String r0 = r4.s0
            if (r0 != 0) goto L45
            android.text.style.StyleSpan r1 = new android.text.style.StyleSpan
            r1.<init>(r2)
            goto L28
        L45:
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
            com.bytedance.ies.ugc.aweme.evil.widget.WeightedStyleSpan r1 = new com.bytedance.ies.ugc.aweme.evil.widget.WeightedStyleSpan
            r1.<init>(r0)
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS88S1000000_37.invoke$20(kotlin.jvm.internal.ALambdaS88S1000000_37, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$33(kotlin.jvm.internal.ALambdaS88S1000000_37 r5, java.lang.Object r6) {
        /*
            X.0ygv r6 = (X.InterfaceC1871460ygv) r6
            java.lang.String r0 = "$this$ifShouldSetText"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = r5.s0
            r4 = 0
            r2 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            if (r0 == 0) goto L72
            X.0iW6 r3 = com.bytedance.locallife.tempo2.view.css.FuncStringParser.LIZIZ(r0)
            java.lang.String r1 = r3.LIZ
            if (r1 == 0) goto L5c
            int r0 = r1.hashCode()
            switch(r0) {
                case 112845: goto L26;
                case 3498292: goto L2f;
                case 1520903384: goto L38;
                case 2060256030: goto L4a;
                default: goto L1d;
            }
        L1d:
            r6.setShaderDrawer(r4)
            r6.setTextColor(r2)
        L23:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L26:
            java.lang.String r0 = "rgb"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L5c
            goto L1d
        L2f:
            java.lang.String r0 = "rgba"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L5c
            goto L1d
        L38:
            java.lang.String r0 = "linear-gradient"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1d
            java.util.List<java.lang.String> r0 = r3.LIZIZ
            X.0mQx r0 = X.C1873000yjP.LIZ(r0)
            r6.setShaderDrawer(r0)
            goto L23
        L4a:
            java.lang.String r0 = "radial-gradient"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1d
            java.util.List<java.lang.String> r0 = r3.LIZIZ
            X.0yjL r0 = X.C1872990yjO.LIZ(r0)
            r6.setShaderDrawer(r0)
            goto L23
        L5c:
            java.util.Map<java.lang.String, java.lang.String> r0 = X.C2404891IyS.LIZ
            java.lang.String r0 = r5.s0
            java.lang.Integer r0 = X.C2404891IyS.LIZIZ(r0)
            if (r0 == 0) goto L6e
            int r0 = r0.intValue()
            r6.setTextColor(r0)
            goto L23
        L6e:
            r6.setTextColor(r2)
            goto L23
        L72:
            r6.setShaderDrawer(r4)
            r6.setTextColor(r2)
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS88S1000000_37.invoke$33(kotlin.jvm.internal.ALambdaS88S1000000_37, java.lang.Object):java.lang.Object");
    }
}

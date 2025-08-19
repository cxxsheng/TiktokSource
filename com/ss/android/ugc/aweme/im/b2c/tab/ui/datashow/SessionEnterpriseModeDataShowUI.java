package com.ss.android.ugc.aweme.im.b2c.tab.ui.datashow;

import X.C040E;
import X.C0FEA;
import X.C0FQE;
import X.C1112204Gn;
import X.C1740710vI2;
import X.C1750190vXK;
import X.C1849320y7D;
import X.C1865650yXY;
import X.C1865670yXa;
import X.C1865680yXb;
import X.C1865690yXc;
import X.C1866710yZG;
import X.C514270JzS;
import X.C557810LnU;
import X.C838250Wnk;
import X.InterfaceC1728110uxi;
import X.InterfaceC559030LpS;
import Y.ACListenerS26S0200000_13;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultMessageTabFlavorService;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.event.SessionPageEventUtils;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.ImResUtilKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class SessionEnterpriseModeDataShowUI extends RipsUI<SessionEnterpriseModeTitleLogic, C1865650yXY> {
    public static final C1865680yXb Companion = new Object() { // from class: X.0yXb
    };
    public DuxImageView background;
    public DuxImageView backgroundIv;
    public LinearLayout containerArea;
    public ImageView dataShowArrowIv;
    public DuxImageView expiredIv;
    public View guideDivider;
    public DuxTextView guideTv;
    public int itemViewCount;
    public LinearLayout optimizeArea;
    public View optimizeDivider;
    public LinearLayout optimizeTitleArea;
    public DuxTextView optimizeTv;
    public DuxImageView subTitleIv;
    public DuxTextView subTitleTv;
    public DuxImageView tagAreaBg;
    public final SimpleDateFormat timeFormat;
    public DuxImageView titleIv;
    public DuxTextView titleTv;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d180d;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1865650yXY initialState() {
        return new C1865650yXY(0);
    }

    private final void observeUIState() {
        getUiState().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C514270JzS(new ALambdaS920S0100000_36(this, 91)));
    }

    private final void resetItemViews() {
        Integer numValueOf;
        LinearLayout linearLayout;
        if (this.itemViewCount == 0) {
            return;
        }
        LinearLayout linearLayout2 = this.containerArea;
        if (linearLayout2 != null && (numValueOf = Integer.valueOf(linearLayout2.indexOfChild(this.dataShowArrowIv))) != null && (linearLayout = this.containerArea) != null) {
            int iIntValue = numValueOf.intValue();
            int i = this.itemViewCount;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViews(linearLayout, iIntValue - i, i);
        }
        this.itemViewCount = 0;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onAttach() {
        super.onAttach();
        RipsLiveDataDslKt.LJFF(RipsLiveDataDslKt.LIZ(RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.im.b2c.tab.ui.datashow.SessionEnterpriseModeDataShowUI.onAttach.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1865650yXY) obj).a);
            }
        })), AFLambdaS365S0000000_12.get$arr$(303)).observe(getLifecycleOwner(), new C514270JzS(new ALambdaS920S0100000_36(this, 92)));
    }

    public final void showExplanation() {
        final DuxTextView duxTextView = this.guideTv;
        if (duxTextView != null) {
            TimonTransmit.android_view_View_post(duxTextView, new Runnable() { // from class: X.0yXZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strRelease;
                    Long lValueOf;
                    C1865650yXY value = this.a.getUiState().getValue();
                    if (value == null || (strRelease = value.e) == null || strRelease.length() == 0) {
                        C1865650yXY value2 = this.a.getUiState().getValue();
                        if (value2 != null && (lValueOf = Long.valueOf(value2.d)) != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("更新时间：");
                            sb.append(this.a.timeFormat.format(new Date(lValueOf.longValue())));
                            sb.append(" 每30分钟更新一次");
                            strRelease = StringBuilderCache.release(sb);
                        } else {
                            strRelease = "";
                        }
                    }
                    this.a.showPureTextPopupWindow(duxTextView, strRelease);
                }
            });
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("button_name", "注释");
        C1866710yZG.LJFF("im_list_evDataCell_comBtn_mc", c1849320y7D.builder());
    }

    public final void initListener() {
        C1865670yXa c1865670yXa;
        C1865650yXY value = getUiState().getValue();
        if (value != null && (c1865670yXa = value.f) != null) {
            LinearLayout linearLayout = this.containerArea;
            if (linearLayout != null) {
                ViewExtensionKt.LIZJ(linearLayout, new ALambdaS509S0200000_36(c1865670yXa, this, 14));
            }
            DuxImageView duxImageView = this.subTitleIv;
            if (duxImageView != null) {
                ViewExtensionKt.LIZJ(duxImageView, new ALambdaS509S0200000_36(c1865670yXa, this, 15));
            }
            LinearLayout linearLayout2 = this.optimizeArea;
            if (linearLayout2 != null) {
                ViewExtensionKt.LIZJ(linearLayout2, new ALambdaS509S0200000_36(this, c1865670yXa, 16));
            }
            LinearLayout linearLayout3 = this.optimizeTitleArea;
            if (linearLayout3 != null) {
                ViewExtensionKt.LIZJ(linearLayout3, new ALambdaS509S0200000_36(c1865670yXa, this, 17));
                return;
            }
            return;
        }
        LinearLayout linearLayout4 = this.containerArea;
        if (linearLayout4 != null) {
            ViewExtensionKt.LIZJ(linearLayout4, new ALambdaS920S0100000_36(this, 89));
        }
        DuxTextView duxTextView = this.guideTv;
        if (duxTextView == null) {
            return;
        }
        ViewExtensionKt.LIZJ(duxTextView, new ALambdaS920S0100000_36(this, 90));
    }

    public final void initStatisticItem() {
        List<C557810LnU> listLIZIZ;
        boolean z;
        final C557810LnU c557810LnU;
        String strLJIIIIZZ;
        String strLIZIZ;
        C1865670yXa c1865670yXa;
        resetItemViews();
        C1865650yXY value = getUiState().getValue();
        final C040E c040e = null;
        if (value != null && (c1865670yXa = value.f) != null) {
            listLIZIZ = c1865670yXa.LIZIZ();
            z = false;
        } else {
            C1865650yXY value2 = getUiState().getValue();
            if (value2 != null) {
                listLIZIZ = value2.b;
                z = true;
            } else {
                return;
            }
        }
        if (listLIZIZ != null) {
            for (C557810LnU c557810LnU2 : listLIZIZ) {
                String strLJFF = c557810LnU2.LJFF();
                if ((strLJFF == null || strLJFF.length() == 0) && ((strLJIIIIZZ = c557810LnU2.LJIIIIZZ()) == null || strLJIIIIZZ.length() == 0)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("name=");
                    sb.append(c557810LnU2.LJFF());
                    sb.append(",value=");
                    sb.append(c557810LnU2.LJIIIIZZ());
                    IMLog.LIZJ(StringBuilderCache.release(sb));
                } else {
                    C040E c040eAddItemView = addItemView(c557810LnU2);
                    if (z && (strLIZIZ = c557810LnU2.LIZIZ()) != null && strLIZIZ.length() != 0) {
                        IMKevaConfig.Companion.getClass();
                        if (C1750190vXK.LIZ().canEnterpriseStatisticGuideBubbleShow(String.valueOf(c557810LnU2.LJ())) && (c557810LnU2.LJI() != null || c040e == null)) {
                            c040e = c040eAddItemView;
                        }
                    }
                }
            }
        }
        if (z && c040e != null) {
            Object tag = c040e.getTag();
            if ((tag instanceof C557810LnU) && (c557810LnU = (C557810LnU) tag) != null) {
                TimonTransmit.android_view_View_post(c040e, new Runnable() { // from class: X.0LnV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.showDataItemPopupWindow(c040e, c557810LnU);
                        IMKevaConfig.Companion.getClass();
                        C1750190vXK.LIZ().setEnterpriseStatisticGuideBubbleShown(String.valueOf(c557810LnU.LJ()), c557810LnU.LIZLLL());
                    }
                });
            }
        }
    }

    public final void mobDataShow() {
        String str;
        List<C557810LnU> list;
        C1865670yXa c1865670yXa;
        C1865650yXY value = getUiState().getValue();
        String string = null;
        if (value != null && (c1865670yXa = value.f) != null) {
            Integer numLJ = c1865670yXa.LJ();
            ConcurrentHashMap<String, Boolean> concurrentHashMap = SessionPageEventUtils.LIZ;
            if (numLJ != null) {
                string = numLJ.toString();
            }
            String strLIZ = SessionPageEventUtils.LIZ("B_qualified_data_show", string);
            if (!SessionPageEventUtils.LIZIZ(strLIZ)) {
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJI(numLJ, "type");
                C1866710yZG.LJFF("B_qualified_data_show", c1849320y7D.builder());
                SessionPageEventUtils.LJIILLIIL(strLIZ);
                return;
            }
            return;
        }
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        C1865650yXY value2 = getUiState().getValue();
        if (value2 != null && (list = value2.b) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((C557810LnU) next).LJ() == 3) {
                    if (next != null) {
                        str = ProfileManager.VERSION;
                    }
                }
            }
            str = "0";
        } else {
            str = "0";
        }
        C1849320y7D c1849320y7D2 = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D2.LJJIFFI("has_quality_score", str);
        C1866710yZG.LJFF("im_list_evDataCell_mv", c1849320y7D2.builder());
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initViewStyle() {
        /*
            Method dump skipped, instructions count: 840
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.b2c.tab.ui.datashow.SessionEnterpriseModeDataShowUI.initViewStyle():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionEnterpriseModeDataShowUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.Lazy, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.timeFormat = new SimpleDateFormat("MM-dd HH:mm", Locale.US);
    }

    private final void mobOptimizeShow(String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("type", str);
        C1866710yZG.LJFF("B_qualified_advice_btn_show", c1849320y7D.builder());
    }

    private final boolean canShowOptimizeBottom(Integer num) {
        if (num == null) {
            return true;
        }
        IMKevaConfig.Companion.getClass();
        Keva uidKeva = C1750190vXK.LIZ().getUidKeva();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("optimize_click_times_");
        sb.append(num);
        if (uidKeva.getInt(StringBuilderCache.release(sb), 0) < 2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.040E, android.view.View] */
    private final C040E addItemView(C557810LnU c557810LnU) {
        final Context context = (Context) getInjectionAware().get(Context.class, null);
        ?? r3 = new LinearLayout(context) { // from class: X.040E
            public DuxTextView a;
            public DuxTextView b;
            public CharSequence c;
            public CharSequence d;

            public final CharSequence getName() {
                return this.c;
            }

            public final CharSequence getValue() {
                return this.d;
            }

            public final void setName(CharSequence value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this.c = value;
                DuxTextView duxTextView = this.a;
                if (duxTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvName");
                    duxTextView = null;
                }
                duxTextView.setText(value);
            }

            public final void setValue(CharSequence value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this.d = value;
                DuxTextView duxTextView = this.b;
                if (duxTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvValue");
                    duxTextView = null;
                }
                duxTextView.setText(value);
            }

            @Override // android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.ri.ses8.enterprisemode.v.EnterpriseStatisticItemView", "com_ss_android_ugc_aweme_im_sdk_module_session_rips_sessionheader_enterprisemode_view_EnterpriseStatisticItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                this.c = "";
                this.d = "";
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1aa2, this);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_name);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.a = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.yq5);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                this.b = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                setOrientation(1);
                setGravity(17);
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.__res_0x7f040928, R.attr.__res_0x7f040ee9}, 0, 0);
                Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
                if (typedArrayObtainStyledAttributes.hasValue(0)) {
                    String string = typedArrayObtainStyledAttributes.getString(0);
                    setName(string == null ? "" : string);
                }
                if (typedArrayObtainStyledAttributes.hasValue(1)) {
                    String string2 = typedArrayObtainStyledAttributes.getString(1);
                    setValue(string2 != null ? string2 : "");
                }
                typedArrayObtainStyledAttributes.recycle();
            }
        };
        String strLJFF = c557810LnU.LJFF();
        CharSequence charSequence = "";
        if (strLJFF == null) {
            strLJFF = "";
        }
        r3.setName(strLJFF);
        CharSequence valueText = getValueText(c557810LnU);
        if (valueText != null) {
            charSequence = valueText;
        }
        r3.setValue(charSequence);
        r3.setTag(c557810LnU);
        LinearLayout linearLayout = this.containerArea;
        if (linearLayout != 0) {
            int iIndexOfChild = linearLayout.indexOfChild(this.dataShowArrowIv);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1, 1.0f);
            if (this.itemViewCount == 0) {
                AhaUtil.Companion.getClass();
                layoutParams.setMarginStart(C1865690yXc.LIZ(0.0f));
            } else {
                AhaUtil.Companion.getClass();
                layoutParams.setMarginStart(C1865690yXc.LIZ(8.0f));
            }
            layoutParams.gravity = 17;
            linearLayout.addView((View) r3, iIndexOfChild, layoutParams);
        }
        this.itemViewCount++;
        return r3;
    }

    public final void addClickOptimizeBottomTimes(Integer num) {
        if (num != null) {
            num.intValue();
            IMKevaConfig.Companion.getClass();
            Keva uidKeva = C1750190vXK.LIZ().getUidKeva();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("optimize_click_times_");
            sb.append(num);
            int i = uidKeva.getInt(StringBuilderCache.release(sb), 0);
            Keva uidKeva2 = C1750190vXK.LIZ().getUidKeva();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("optimize_click_times_");
            sb2.append(num);
            uidKeva2.storeInt(StringBuilderCache.release(sb2), i + 1);
        }
    }

    private final CharSequence getValueText(C557810LnU c557810LnU) {
        Triple<Integer, Integer, Integer> tripleLJII = c557810LnU.LJII();
        if (tripleLJII == null) {
            return c557810LnU.LJIIIIZZ();
        }
        String strLIZ = C0FEA.LIZ(tripleLJII.getFirst().intValue());
        int color = ImResUtilKt.getColor(tripleLJII.getSecond().intValue());
        int color2 = ImResUtilKt.getColor(tripleLJII.getThird().intValue());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c557810LnU.LJIIIIZZ());
        sb.append(strLIZ);
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
        Context contextLIZJ = C1740710vI2.LIZJ();
        AhaUtil.Companion.getClass();
        C838250Wnk c838250Wnk = new C838250Wnk(contextLIZJ, C1865690yXc.LJ(10.0f), strLIZ, Integer.valueOf(color), Integer.valueOf(color2), C1865690yXc.LJ(14.0f), C1865690yXc.LIZ(2.0f), C1865690yXc.LIZ(2.0f), 0.0f);
        c838250Wnk.l = C1865690yXc.LIZ(3.0f);
        c838250Wnk.LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c838250Wnk, spannableString.length() - strLIZ.length(), spannableString.length(), 33);
        return spannableString;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0088, code lost:
    
        if (r3.intValue() == r1) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initOptimizeView(X.C1865670yXa r6) {
        /*
            r5 = this;
            r4 = 0
            if (r6 == 0) goto L8b
            java.lang.Integer r2 = r6.LJ()
            com.ss.android.ugc.aweme.im.b2c.api.HighMerchantStatus r0 = com.ss.android.ugc.aweme.im.b2c.api.HighMerchantStatus.NotReachedThreshold
            int r1 = r0.getType()
            if (r2 == 0) goto L8b
            int r0 = r2.intValue()
            if (r0 != r1) goto L8b
            r0 = 1
        L16:
            r2 = 8
            if (r0 != 0) goto L2e
            if (r6 == 0) goto La8
            java.lang.Integer r3 = r6.LJ()
            com.ss.android.ugc.aweme.im.b2c.api.HighMerchantStatus r0 = com.ss.android.ugc.aweme.im.b2c.api.HighMerchantStatus.NotMet
            int r1 = r0.getType()
            if (r3 == 0) goto L78
            int r0 = r3.intValue()
            if (r0 != r1) goto L78
        L2e:
            java.lang.Integer r0 = r6.LJ()
            boolean r0 = r5.canShowOptimizeBottom(r0)
            if (r0 == 0) goto L8d
            android.widget.LinearLayout r0 = r5.optimizeTitleArea
            if (r0 == 0) goto L3f
            r0.setVisibility(r2)
        L3f:
            android.view.View r0 = r5.optimizeDivider
            if (r0 == 0) goto L46
            r0.setVisibility(r4)
        L46:
            android.widget.LinearLayout r0 = r5.optimizeArea
            if (r0 == 0) goto L4d
            r0.setVisibility(r4)
        L4d:
            java.lang.Integer r2 = r6.LJ()
            com.ss.android.ugc.aweme.im.b2c.api.HighMerchantStatus r0 = com.ss.android.ugc.aweme.im.b2c.api.HighMerchantStatus.NotReachedThreshold
            int r1 = r0.getType()
            if (r2 == 0) goto L6e
            int r0 = r2.intValue()
            if (r0 != r1) goto L6e
            com.bytedance.dux.text.DuxTextView r1 = r5.optimizeTv
            if (r1 == 0) goto L68
            java.lang.String r0 = "查看优化建议，提升接待能力"
            r1.setText(r0)
        L68:
            java.lang.String r0 = "item"
            r5.mobOptimizeShow(r0)
            return
        L6e:
            com.bytedance.dux.text.DuxTextView r1 = r5.optimizeTv
            if (r1 == 0) goto L68
            java.lang.String r0 = "开启相关功能，提升接待能力"
            r1.setText(r0)
            goto L68
        L78:
            java.lang.Integer r3 = r6.LJ()
            com.ss.android.ugc.aweme.im.b2c.api.HighMerchantStatus r0 = com.ss.android.ugc.aweme.im.b2c.api.HighMerchantStatus.GracePeriod
            int r1 = r0.getType()
            if (r3 == 0) goto La8
            int r0 = r3.intValue()
            if (r0 != r1) goto La8
            goto L2e
        L8b:
            r0 = 0
            goto L16
        L8d:
            android.widget.LinearLayout r0 = r5.optimizeTitleArea
            if (r0 == 0) goto L94
            r0.setVisibility(r4)
        L94:
            android.widget.LinearLayout r0 = r5.optimizeArea
            if (r0 == 0) goto L9b
            r0.setVisibility(r2)
        L9b:
            android.view.View r0 = r5.optimizeDivider
            if (r0 == 0) goto La2
            r0.setVisibility(r2)
        La2:
            java.lang.String r0 = "label"
            r5.mobOptimizeShow(r0)
            return
        La8:
            android.widget.LinearLayout r0 = r5.optimizeTitleArea
            if (r0 == 0) goto Laf
            r0.setVisibility(r2)
        Laf:
            android.view.View r0 = r5.optimizeDivider
            if (r0 == 0) goto Lb6
            r0.setVisibility(r2)
        Lb6:
            android.widget.LinearLayout r0 = r5.optimizeArea
            if (r0 == 0) goto Lbd
            r0.setVisibility(r2)
        Lbd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.b2c.tab.ui.datashow.SessionEnterpriseModeDataShowUI.initOptimizeView(X.0yXa):void");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        this.background = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.ao2);
        this.backgroundIv = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.bal);
        this.titleIv = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.z4u);
        this.titleTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.vz6);
        this.expiredIv = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.h3h);
        this.optimizeTitleArea = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.soa);
        this.subTitleTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.uqu);
        this.subTitleIv = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.zdb);
        this.tagAreaBg = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.zxf);
        this.containerArea = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.zxe);
        this.guideTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.kfl);
        this.guideDivider = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.f_b_res_0x7f0a2cbe);
        this.dataShowArrowIv = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.fo1);
        this.optimizeDivider = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.sn__res_0x7f0a7b3d);
        this.optimizeArea = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.sn__res_0x7f0a7b3e);
        this.optimizeTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(myView, R.id.sob);
        DefaultMessageTabFlavorService.LJIJI().LJFF(myView);
        observeUIState();
    }

    public final void mobDataClick(String str, String str2) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("click_type", str2);
        C1866710yZG.LJFF(str, c1849320y7D.builder());
    }

    private final void mobItemPopupShow(int i, Integer num) {
        String string;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("item_type", String.valueOf(i));
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        pairArr[1] = TuplesKt.to("tag_type", string);
        pairArr[2] = TuplesKt.to("current_uid", C0FQE.LIZ());
        C1866710yZG.LJFF("im_enterprise_mode_data_item_bubble_show", MapsKt__MapsKt.mapOf(pairArr));
    }

    public final void mobItemPopupClick(int i, Integer num) {
        String string;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("item_type", String.valueOf(i));
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        pairArr[1] = TuplesKt.to("tag_type", string);
        pairArr[2] = TuplesKt.to("current_uid", C0FQE.LIZ());
        C1866710yZG.LJFF("im_enterprise_mode_data_item_bubble_click", MapsKt__MapsKt.mapOf(pairArr));
    }

    public final void showPureTextPopupWindow(View view, String str) {
        PopoverHelper popoverHelper = PopoverHelper.LIZ;
        DuxPopover.Builder builder = new DuxPopover.Builder((Activity) getInjectionAware().get(Activity.class, null));
        builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) getInjectionAware().get(Context.class, null), R.color.__res_0x7f0601d2));
        builder.LJIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) getInjectionAware().get(Context.class, null), R.color.ConstTextInverse);
        builder.setBubbleText(str);
        popoverHelper.showPopoverSmartly(builder.build(), view, 80, false, 0.0f, 0, 0, false);
    }

    public final void showDataItemPopupWindow(View view, C557810LnU c557810LnU) {
        String strLIZIZ = c557810LnU.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        String strLIZJ = c557810LnU.LIZJ();
        if (strLIZJ != null && strLIZJ.length() != 0) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1112204Gn c1112204Gn = new C1112204Gn(context);
            Integer numLIZ = c557810LnU.LIZ();
            if (numLIZ != null) {
                c1112204Gn.setLeftIcon(numLIZ.intValue());
            }
            c1112204Gn.setTips(strLIZIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1112204Gn, new ACListenerS26S0200000_13(c557810LnU, this, 25));
            PopoverHelper popoverHelper = PopoverHelper.LIZ;
            DuxPopover.Builder builder = new DuxPopover.Builder((Activity) getInjectionAware().get(Activity.class, null));
            builder.setUseDefaultView(false);
            builder.setView(c1112204Gn);
            builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) getInjectionAware().get(Context.class, null), R.color.__res_0x7f0601d2));
            builder.LJIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Context) getInjectionAware().get(Context.class, null), R.color.ConstTextInverse);
            popoverHelper.showPopoverSmartly(builder.build(), view, 80, false, 0.0f, 0, 0, false);
            mobItemPopupShow(c557810LnU.LJ(), c557810LnU.LJI());
            return;
        }
        showPureTextPopupWindow(view, strLIZIZ);
        mobItemPopupShow(c557810LnU.LJ(), c557810LnU.LJI());
    }
}

package com.ss.android.ugc.aweme.hotspot.hotsearch.comment.view;

import X.AbstractC859590Xh4;
import X.C0XNL;
import X.C2279308pg;
import X.C859370Xgi;
import X.C859460Xgr;
import Y.ATListenerS615S0100000_4;
import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.GrayRelativeLayout;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.hotspot.hotflow.data.model.AdditionalInfoStruct;
import com.ss.android.ugc.aweme.hotspot.hotflow.view.MaxLinesEllipsizeEndTextView;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.intent.HotSearchCommentParam;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class HotSearchCommentHeaderNewView extends AbstractC859590Xh4 {
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public String j;
    public String k;
    public C859370Xgi l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10425m;
    public final String n;
    public boolean o;

    @Override // X.AbstractC859590Xh4
    public final void LIZIZ() {
    }

    @Override // X.AbstractC859590Xh4
    public void setPlaceHolderVisibility(int i) {
    }

    private final DuxTextView getBoardNumTv() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    private final DuxTextView getDiscussCountTv() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    private final ViewGroup getDiscussInfoLayout() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    private final ImageView getHeadHotspotIcon() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    private final DuxTextView getHeadTitleTv() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    private final TextView getViewpointTv() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final MaxLinesEllipsizeEndTextView getDetailInfoTv() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (MaxLinesEllipsizeEndTextView) value;
    }

    public final void LJ() {
        if (this.f10425m) {
            getDetailInfoTv().setMaxLength(-1);
            MaxLinesEllipsizeEndTextView detailInfoTv = getDetailInfoTv();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(' ');
            sb.append(getContext().getString(R.string.__res_0x7f11314c));
            detailInfoTv.setEndText(StringBuilderCache.release(sb));
            getDetailInfoTv().setMaxLines(100);
            getDetailInfoTv().setText(this.k, TextView.BufferType.SPANNABLE);
            getDetailInfoTv().LJJIIJ();
            this.f10425m = false;
            return;
        }
        getDetailInfoTv().setMaxLength(-1);
        MaxLinesEllipsizeEndTextView detailInfoTv2 = getDetailInfoTv();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.n);
        sb2.append(' ');
        sb2.append(getContext().getString(R.string.__res_0x7f112c77));
        detailInfoTv2.setEndText(StringBuilderCache.release(sb2));
        getDetailInfoTv().setMaxLines(1);
        getDetailInfoTv().LJJIIJ();
        this.f10425m = true;
    }

    @Override // X.AbstractC859590Xh4
    public void setGray(boolean z) {
        ((GrayRelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d_d_res_0x7f0a204f)).setShouldUseGrayStyle(z);
    }

    @Override // X.AbstractC859590Xh4
    public void setHeadViewAlpha(float f) {
        getDiscussInfoLayout().setAlpha(f);
        getDetailInfoTv().setAlpha(f);
        getHeadTitleTv().setAlpha(f);
        getViewpointTv().setAlpha(f);
    }

    @Override // X.AbstractC859590Xh4, com.ss.android.ugc.aweme.common.widget.GrayFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot1.com4.v.HotSearchCommentHeaderNewView", "com_ss_android_ugc_aweme_hotspot_hotsearch_comment_view_HotSearchCommentHeaderNewView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSearchCommentHeaderNewView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d15ff, this, true);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 473));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 474));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 472));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 471));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 470));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 318));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 475));
        this.j = "";
        this.k = "";
        this.f10425m = true;
        this.n = "...";
    }

    @Override // X.AbstractC859590Xh4
    public final void LIZ(C859370Xgi vm, final Long l) {
        final boolean z;
        final String hotspotDesc;
        String previousPage;
        ComponentActivity componentActivity;
        C859370Xgi c859370Xgi;
        MutableLiveData<AdditionalInfoStruct> mutableLiveData;
        HotSearchCommentParam hotSearchCommentParam;
        HotSearchCommentParam hotSearchCommentParam2;
        Long bigEventId;
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.l = vm;
        HotSearchCommentParam hotSearchCommentParam3 = vm.c;
        if (hotSearchCommentParam3 != null && (bigEventId = hotSearchCommentParam3.getBigEventId()) != null && bigEventId.longValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        C859370Xgi c859370Xgi2 = this.l;
        if (c859370Xgi2 != null && (hotSearchCommentParam2 = c859370Xgi2.c) != null) {
            hotspotDesc = hotSearchCommentParam2.getHotspotDesc();
        } else {
            hotspotDesc = null;
        }
        C859370Xgi c859370Xgi3 = this.l;
        if (c859370Xgi3 != null && (hotSearchCommentParam = c859370Xgi3.c) != null) {
            previousPage = hotSearchCommentParam.getPreviousPage();
        } else {
            previousPage = null;
        }
        final boolean zAreEqual = Intrinsics.areEqual(previousPage, "search_discussion_tab");
        if (l != null && l.longValue() > 0) {
            LIZLLL(hotspotDesc, z);
            if (!zAreEqual) {
                LIZJ(l.longValue(), null, null, z);
            }
        }
        Context context = getContext();
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (c859370Xgi = this.l) != null && (mutableLiveData = c859370Xgi.e) != null) {
            mutableLiveData.observe(componentActivity, new C2279308pg(new Function1<AdditionalInfoStruct, Unit>() { // from class: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.view.HotSearchCommentHeaderNewView$bindView$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AdditionalInfoStruct additionalInfoStruct) {
                    long jLongValue;
                    String hotlistParam;
                    AdditionalInfoStruct additionalInfoStruct2 = additionalInfoStruct;
                    if (additionalInfoStruct2 == null || !Intrinsics.areEqual(additionalInfoStruct2.getShowLoading(), Boolean.TRUE)) {
                        HotSearchCommentHeaderNewView hotSearchCommentHeaderNewView = this.this$0;
                        String hotspotDesc2 = hotspotDesc;
                        String billBoardHeader = null;
                        if (hotspotDesc2 == null || hotspotDesc2.length() <= 0) {
                            if (additionalInfoStruct2 != null) {
                                hotspotDesc2 = additionalInfoStruct2.getHotspotDesc();
                            } else {
                                hotspotDesc2 = null;
                            }
                        }
                        hotSearchCommentHeaderNewView.LIZLLL(hotspotDesc2, z);
                        if (!zAreEqual) {
                            HotSearchCommentHeaderNewView hotSearchCommentHeaderNewView2 = this.this$0;
                            Long discussingPV = l;
                            if (discussingPV != null || (additionalInfoStruct2 != null && (discussingPV = additionalInfoStruct2.getDiscussingPV()) != null)) {
                                jLongValue = discussingPV.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            boolean z2 = z;
                            if (additionalInfoStruct2 != null) {
                                hotlistParam = additionalInfoStruct2.getHotlistParam();
                                billBoardHeader = additionalInfoStruct2.getBillBoardHeader();
                            } else {
                                hotlistParam = null;
                            }
                            hotSearchCommentHeaderNewView2.LIZJ(jLongValue, hotlistParam, billBoardHeader, z2);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }));
        }
        if (zAreEqual) {
            ViewExKt.LIZJ(DuxUnitExtensionKt.dp2px(10), getHeadTitleTv());
        }
        if (!z) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, getHeadTitleTv(), new ALambdaS904S0100000_20(this, 239));
        }
    }

    public final void LIZLLL(String str, boolean z) {
        String searchParam;
        String previousPage;
        HotSearchCommentParam hotSearchCommentParam;
        HotSearchCommentParam hotSearchCommentParam2;
        HotSearchCommentParam hotSearchCommentParam3;
        if (str == null) {
            str = "";
        }
        this.k = str;
        if (str.length() != 0 && !z) {
            getDetailInfoTv().setVisibility(0);
            getDetailInfoTv().setMovementMethod(LinkMovementMethod.getInstance());
            TimonTransmit.android_view_View_post(getDetailInfoTv(), new Runnable() { // from class: com.ss.android.ugc.aweme.hotspot.hotsearch.comment.view.HotSearchCommentHeaderNewView$bindDetailInfoView$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.k.length() == 0) {
                        this.a.getDetailInfoTv().setVisibility(8);
                        return;
                    }
                    MaxLinesEllipsizeEndTextView detailInfoTv = this.a.getDetailInfoTv();
                    HotSearchCommentHeaderNewView hotSearchCommentHeaderNewView = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(hotSearchCommentHeaderNewView.n);
                    sb.append(' ');
                    sb.append(detailInfoTv.getContext().getString(R.string.__res_0x7f112c77));
                    detailInfoTv.setEndText(StringBuilderCache.release(sb));
                    detailInfoTv.setMaxLines(1);
                    detailInfoTv.setText(hotSearchCommentHeaderNewView.k, TextView.BufferType.SPANNABLE);
                    detailInfoTv.setMovementMethod(LinkMovementMethod.getInstance());
                    detailInfoTv.setLinksClickable(true);
                    detailInfoTv.setTextColorId(Integer.valueOf(R.color.__res_0x7f060289));
                    detailInfoTv.setEndTextColorId(Integer.valueOf(R.color.white));
                    detailInfoTv.setEndTextBold(true);
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.a.getDetailInfoTv(), new ATListenerS615S0100000_4(this.a, 8));
                    this.a.getDetailInfoTv().setClickEndTextCallBack(new ALambdaS835S0100000_4(this.a, 317));
                    ViewExtensionFunctionsKt.onDebounceClick(500L, this.a.getDetailInfoTv(), new ALambdaS904S0100000_20(this.a, 238));
                }
            });
            if (!this.o) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                C859370Xgi c859370Xgi = this.l;
                String hotspotParam = null;
                if (c859370Xgi != null && (hotSearchCommentParam3 = c859370Xgi.c) != null) {
                    searchParam = hotSearchCommentParam3.getSearchParam();
                } else {
                    searchParam = null;
                }
                eventMapBuilderNewBuilder.appendParam("search_params", searchParam);
                eventMapBuilderNewBuilder.appendParam("enter_from", "hotspot_discussion");
                C859370Xgi c859370Xgi2 = this.l;
                if (c859370Xgi2 != null && (hotSearchCommentParam2 = c859370Xgi2.c) != null) {
                    previousPage = hotSearchCommentParam2.getPreviousPage();
                } else {
                    previousPage = null;
                }
                eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
                C859370Xgi c859370Xgi3 = this.l;
                if (c859370Xgi3 != null && (hotSearchCommentParam = c859370Xgi3.c) != null) {
                    hotspotParam = hotSearchCommentParam.getHotspotParam();
                }
                eventMapBuilderNewBuilder.appendParam("hotspot_params", hotspotParam);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_desc_module_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.view.HotSearchCommentHeaderNewView", "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.view.HotSearchCommentHeaderNewView", "bindHotDesc", "(Ljava/lang/String;Z)V", "0");
                this.o = true;
                return;
            }
            return;
        }
        getDetailInfoTv().setVisibility(8);
    }

    public final void LIZJ(long j, String str, String str2, boolean z) {
        int iOptInt;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String strLIZ = C859460Xgr.LIZ(j, context);
        this.j = strLIZ;
        if (strLIZ.length() == 0) {
            getDiscussInfoLayout().setVisibility(8);
            return;
        }
        getDiscussInfoLayout().setVisibility(0);
        getDiscussCountTv().setText(this.j);
        if (z) {
            return;
        }
        if (str == null) {
            str2 = "";
        } else {
            JSONObject jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(str);
            int i = -1;
            if (jSONObjectOrNull != null && 1 <= (iOptInt = jSONObjectOrNull.optInt("rank")) && iOptInt < 51) {
                i = iOptInt;
            }
            if (str2 == null) {
                str2 = "热榜";
            }
            if (i > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append("TOP");
                sb.append(i);
                str2 = StringBuilderCache.release(sb);
            }
        }
        if (str2.length() <= 0) {
            return;
        }
        DuxTextView boardNumTv = getBoardNumTv();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" · ");
        sb2.append(str2);
        boardNumTv.setText(StringBuilderCache.release(sb2));
    }
}

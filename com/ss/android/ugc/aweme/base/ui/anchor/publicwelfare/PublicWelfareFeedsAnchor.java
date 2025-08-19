package com.ss.android.ugc.aweme.base.ui.anchor.publicwelfare;

import X.C1031790cqc;
import X.C1351460lAD;
import X.C1540170q4a;
import X.C1972707hK;
import X.C543870LEo;
import X.C882420Ycn;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior;
import com.bytedance.ies.bullet.service.popup.PopupFragmentConfig;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.anchor.BaseAnimateAnchor;
import com.ss.android.ugc.aweme.commercialize.anchors.AnchorService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.IInterceptVideoPlay;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.video_intercept.InterceptVideoPlayImpl;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class PublicWelfareFeedsAnchor extends BaseAnimateAnchor {
    public final Activity F;
    public final String G;
    public final VideoItemParams H;
    public HashMap<String, String> I;

    /* renamed from: J, reason: collision with root package name */
    public long f8680J;
    public final Lazy K;
    public boolean L;

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseAnimateAnchor
    public final void LJJIII() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LJJIIZ(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_title_change", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.ui.anchor.publicwelfare.PublicWelfareFeedsAnchor", "com.ss.android.ugc.aweme.base.ui.anchor.publicwelfare.PublicWelfareFeedsAnchor", "mobAnchorChangeRealImpl", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() {
        String requestId;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.G);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        LogPbBean logPbBean = new LogPbBean();
        Aweme aweme = this.l;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        logPbBean.setImprId(requestId);
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZ(logPbBean));
        LJJIIZ(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.ui.anchor.publicwelfare.PublicWelfareFeedsAnchor", "com.ss.android.ugc.aweme.base.ui.anchor.publicwelfare.PublicWelfareFeedsAnchor", "mobAnchorShowRealImpl", "()V", "0");
    }

    public final void LJJIIZI(boolean z) {
        int i;
        int iHashCode;
        if (z == this.L) {
            return;
        }
        this.L = z;
        Activity activity = this.F;
        if (activity instanceof IMainActivity) {
            i = 1;
        } else {
            i = 2;
        }
        if (activity != null) {
            iHashCode = activity.hashCode();
        } else {
            iHashCode = 0;
        }
        EventBusWrapper.post(new C1351460lAD(z, i, 8, iHashCode));
    }

    public final void LJJIIJZLJL(boolean z) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        float f;
        DisplayMetrics displayMetrics;
        float f2;
        DisplayMetrics displayMetrics2;
        DmtTextView dmtTextView = this.h;
        ViewGroup.LayoutParams layoutParams = null;
        if (dmtTextView != null) {
            layoutParams = dmtTextView.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (z) {
                f = -4;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f = 0;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
            if (z) {
                f2 = 4;
                displayMetrics2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f2 = 0;
                displayMetrics2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, displayMetrics2));
            DmtTextView dmtTextView2 = this.h;
            if (dmtTextView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView2, marginLayoutParams);
            }
        }
    }

    public final void LJJIIZ(EventMapBuilder eventMapBuilder) {
        String aid;
        String authorUid;
        String id;
        AnchorInfo anchorInfo;
        String title;
        AnchorInfo anchorInfo2;
        Aweme aweme = this.l;
        String str = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.l;
        if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilder.appendParam("author_id", authorUid);
        Aweme aweme3 = this.l;
        if (aweme3 == null || (anchorInfo2 = aweme3.getAnchorInfo()) == null || (id = anchorInfo2.getId()) == null) {
            id = "";
        }
        eventMapBuilder.appendParam("anchor_id", id);
        Aweme aweme4 = this.l;
        if (aweme4 != null && (anchorInfo = aweme4.getAnchorInfo()) != null && (title = anchorInfo.getTitle()) != null) {
            str = title;
        }
        eventMapBuilder.appendParam("anchor_title", str);
        HashMap<String, String> map = this.I;
        if (map != null) {
            eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        }
        C1031790cqc.LIZ(eventMapBuilder, this.o);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void mobAnchorClickRealImpl(Integer num) {
        String requestId;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.G);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        LogPbBean logPbBean = new LogPbBean();
        Aweme aweme = this.l;
        if (aweme == null || (requestId = aweme.getRequestId()) == null) {
            requestId = "";
        }
        logPbBean.setImprId(requestId);
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZ(logPbBean));
        LJJIIZ(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.ui.anchor.publicwelfare.PublicWelfareFeedsAnchor", "com.ss.android.ugc.aweme.base.ui.anchor.publicwelfare.PublicWelfareFeedsAnchor", "mobAnchorClickRealImpl", "(Ljava/lang/Integer;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onClick(View view) throws IllegalAccessException, InstantiationException {
        Aweme aweme;
        String openUrl;
        boolean z;
        String str;
        final FragmentActivity fragmentActivity;
        if (System.currentTimeMillis() - this.f8680J < 2000) {
            return;
        }
        super.onClick(view);
        Activity activity = this.F;
        if (activity != null && (aweme = this.l) != null) {
            final String str2 = this.G;
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            if (anchorInfo != null && (openUrl = anchorInfo.getOpenUrl()) != null) {
                Uri uri = Uri.parse(openUrl);
                String queryParameter = uri.getQueryParameter("scale_video");
                if (!Intrinsics.areEqual("true", queryParameter) && !Intrinsics.areEqual(ProfileManager.VERSION, queryParameter)) {
                    z = false;
                } else {
                    z = true;
                }
                boolean zStartsWith$default = StringsKt__StringsJVMKt.startsWith$default(openUrl, "aweme://lynxview_popup", false, 2, null);
                if (z && zStartsWith$default) {
                    Uri.Builder builderBuildUpon = uri.buildUpon();
                    if (str2 == null) {
                        str = "";
                    } else {
                        str = str2;
                    }
                    Uri uriBuild = builderBuildUpon.appendQueryParameter("enter_from", str).build();
                    if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
                        Intrinsics.checkNotNull(uriBuild);
                        PopupFragmentConfig popupFragmentConfig = new PopupFragmentConfig("default_bid", uriBuild, new Bundle(), fragmentActivity);
                        C1540170q4a c1540170q4a = AbsPopupFragment.Companion;
                        C543870LEo c543870LEo = new C543870LEo();
                        c1540170q4a.getClass();
                        AbsPopupFragment absPopupFragmentLIZ = C1540170q4a.LIZ(popupFragmentConfig, c543870LEo, AbsPopupFragment.class);
                        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                        final Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
                        final float dragHeight = popupFragmentConfig.getDragHeight();
                        final float height = popupFragmentConfig.getHeight();
                        absPopupFragmentLIZ.addPopupDragCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0e6u
                            @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                            public final void onBottomSheetDismissed() {
                                booleanRef.element = true;
                                if (booleanRef2.element) {
                                    IInterceptVideoPlay iInterceptVideoPlayLIZJ = InterceptVideoPlayImpl.LIZJ();
                                    String str3 = str2;
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    iInterceptVideoPlayLIZJ.LIZIZ(false, str3, "PublicWelfareFeedsAnchor", fragmentActivity, false, false, null);
                                    booleanRef2.element = false;
                                }
                                this.LJJIIZI(false);
                                DialogShowingManager.Companion.getInstance(fragmentActivity).setPublicWelfareAnchorPanelShowing(false);
                            }

                            @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                            public final void onExitOutProgressUpdate(float f) {
                                if (booleanRef.element) {
                                    return;
                                }
                                float f2 = (1 - f) * height;
                                OnShowHeightChangeListener onShowHeightChangeListener = (OnShowHeightChangeListener) this.K.getValue();
                                if (onShowHeightChangeListener != null) {
                                    onShowHeightChangeListener.onShowHeightChange(f2, height);
                                }
                            }

                            @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                            public final void onEnterInProgressUpdate(float f) {
                                float f2 = height * f;
                                OnShowHeightChangeListener onShowHeightChangeListener = (OnShowHeightChangeListener) this.K.getValue();
                                if (onShowHeightChangeListener != null) {
                                    onShowHeightChangeListener.onShowHeightChange(f2, height);
                                }
                                if (f > 0.0f && !booleanRef3.element) {
                                    DialogShowingManager.Companion.getInstance(fragmentActivity).setPublicWelfareAnchorPanelShowing(true);
                                    this.LJJIIZI(true);
                                    booleanRef3.element = true;
                                }
                            }

                            @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                            public final void onSlide(View bottomSheet, float f) {
                                float f2;
                                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                Ref.BooleanRef booleanRef4 = booleanRef;
                                if (booleanRef4.element) {
                                    return;
                                }
                                boolean z2 = true;
                                if (f > 0.0f) {
                                    float f3 = height;
                                    f2 = f3 + ((dragHeight - f3) * f);
                                } else {
                                    f2 = height * (1 + f);
                                }
                                if (f2 != 0.0f) {
                                    z2 = false;
                                }
                                booleanRef4.element = z2;
                                if (z2) {
                                    this.LJJIIZI(false);
                                }
                                OnShowHeightChangeListener onShowHeightChangeListener = (OnShowHeightChangeListener) this.K.getValue();
                                if (onShowHeightChangeListener != null) {
                                    onShowHeightChangeListener.onShowHeightChange(f2, height);
                                }
                            }

                            @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                            public final void onStateChanged(View bottomSheet, int i) {
                                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                String str3 = "";
                                if (i != 3) {
                                    if (i != 4) {
                                        if (i == 5) {
                                            if (booleanRef2.element) {
                                                IInterceptVideoPlay iInterceptVideoPlayLIZJ = InterceptVideoPlayImpl.LIZJ();
                                                String str4 = str2;
                                                if (str4 != null) {
                                                    str3 = str4;
                                                }
                                                iInterceptVideoPlayLIZJ.LIZIZ(false, str3, "PublicWelfareFeedsAnchor", fragmentActivity, false, false, null);
                                                booleanRef2.element = false;
                                            }
                                            DialogShowingManager.Companion.getInstance(fragmentActivity).setPublicWelfareAnchorPanelShowing(false);
                                            return;
                                        }
                                        return;
                                    }
                                    if (booleanRef2.element) {
                                        IInterceptVideoPlay iInterceptVideoPlayLIZJ2 = InterceptVideoPlayImpl.LIZJ();
                                        String str5 = str2;
                                        if (str5 != null) {
                                            str3 = str5;
                                        }
                                        iInterceptVideoPlayLIZJ2.LIZIZ(false, str3, "PublicWelfareFeedsAnchor", fragmentActivity, false, false, null);
                                        booleanRef2.element = false;
                                    }
                                    DialogShowingManager.Companion.getInstance(fragmentActivity).setPublicWelfareAnchorPanelShowing(true);
                                    return;
                                }
                                if (!booleanRef2.element) {
                                    IInterceptVideoPlay iInterceptVideoPlayLIZJ3 = InterceptVideoPlayImpl.LIZJ();
                                    String str6 = str2;
                                    if (str6 != null) {
                                        str3 = str6;
                                    }
                                    iInterceptVideoPlayLIZJ3.LIZIZ(true, str3, "PublicWelfareFeedsAnchor", fragmentActivity, false, false, null);
                                    booleanRef2.element = true;
                                }
                                DialogShowingManager.Companion.getInstance(fragmentActivity).setPublicWelfareAnchorPanelShowing(true);
                            }
                        });
                        absPopupFragmentLIZ.show(fragmentActivity.getSupportFragmentManager(), "BulletPopUp");
                    }
                } else {
                    new AnchorService().openSchema(activity, aweme, str2, Boolean.FALSE, null);
                }
            }
            this.f8680J = System.currentTimeMillis();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseAnimateAnchor, com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJIILLIIL(JSONObject jSONObject, Aweme aweme) {
        AnchorInfo anchorInfo;
        String logExtra;
        HashMap<String, String> map;
        super.LJIILLIIL(jSONObject, aweme);
        String str = null;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (logExtra = anchorInfo.getLogExtra()) != null) {
            try {
                map = (HashMap) GsonUtil.fromJson(logExtra, (Class) new HashMap().getClass());
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.an.pub59.pub60", "bi", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                map = null;
            }
            this.I = map;
        }
        String strOptString = this.E.optString("anchor_sub_title");
        if (!TextUtils.isEmpty(strOptString)) {
            str = strOptString;
        }
        if (str != null) {
            DmtTextView dmtTextView = this.h;
            if (dmtTextView != null) {
                dmtTextView.setText(str);
            }
            LJJIIJZLJL(true);
            DmtTextView dmtTextView2 = this.h;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(0);
                return;
            }
            return;
        }
        DmtTextView dmtTextView3 = this.h;
        if (dmtTextView3 != null) {
            dmtTextView3.setVisibility(8);
        }
        LJJIIJZLJL(false);
        DmtTextView dmtTextView4 = this.h;
        if (dmtTextView4 == null) {
            return;
        }
        dmtTextView4.setText("");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublicWelfareFeedsAnchor(ViewGroup parent, Activity activity, String str, VideoItemParams videoItemParams) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.F = activity;
        this.G = str;
        this.H = videoItemParams;
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 188));
    }
}

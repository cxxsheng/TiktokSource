package com.ss.android.ugc.aweme.profile.panda.identityTags;

import X.C0LM9;
import X.C0XNL;
import X.C1008803qF;
import X.C10W6;
import X.C1920330zxk;
import X.C19264110Ia;
import X.C19284110Ps;
import X.C19293810Tl;
import X.C19294110To;
import X.C19294310Tq;
import X.C19294710Tu;
import X.C19306110Ye;
import X.C19348710g6;
import X.C1975207hj;
import X.C410370FwG;
import X.C552101ym;
import Y.ACListenerS50S0200000_38;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.common.CenterImageSpan;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.android.flexbox.FlexboxLayout;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.im.extension.UnitExtensionKt;
import com.ss.android.ugc.aweme.live_ad.LiveAdOuterService;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.profile.model.IdentityTagInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.identityTags.IdentityTagsLayout;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class IdentityTagsLayout extends LinearLayout {
    public final List<C19264110Ia> a;
    public final FlexboxLayout b;
    public DuxImageView c;
    public ShapeDrawable d;
    public User e;
    public Aweme f;
    public IdentityTagInfo g;
    public AdDownloadModel h;
    public int i;
    public final int j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11829m;
    public final Lazy n;
    public final Lazy o;

    private final C19294710Tu getEndorsementTagComponent() {
        return (C19294710Tu) this.n.getValue();
    }

    private final C19294110To getStartAtlasTagComponent() {
        return (C19294110To) this.f11829m.getValue();
    }

    public final String getEnterFrom() {
        if (C10W6.LJIL(this.e)) {
            return "personal_homepage";
        }
        return "others_homepage";
    }

    public final C19293810Tl getEnterpriseTagComponent() {
        return (C19293810Tl) this.k.getValue();
    }

    public final C19294310Tq getIdentityTagPageDurationComponent() {
        return (C19294310Tq) this.o.getValue();
    }

    public final C0LM9 getSocialTagComponent() {
        return (C0LM9) this.l.getValue();
    }

    private final CenterImageSpan getDefaultCenterImageSpan() {
        if (this.d == null) {
            ShapeDrawable shapeDrawable = new ShapeDrawable();
            ProfileLargeFontModeUtil.LIZ.getClass();
            shapeDrawable.setIntrinsicWidth(ProfileLargeFontModeUtil.LJIILIIL(12));
            shapeDrawable.setIntrinsicHeight(ProfileLargeFontModeUtil.LJIILIIL(12));
            shapeDrawable.setAlpha(0);
            shapeDrawable.setBounds(0, 0, ProfileLargeFontModeUtil.LJIILIIL(12), ProfileLargeFontModeUtil.LJIILIIL(12));
            this.d = shapeDrawable;
        }
        return new CenterImageSpan(this.d);
    }

    public final List<IdentityTagInfo> getHiddenTagsList() {
        FlexboxLayout flexboxLayout = this.b;
        if (flexboxLayout == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<C19264110Ia> list = this.a;
        ArrayList arrayList = new ArrayList();
        for (C19264110Ia c19264110Ia : list) {
            if (flexboxLayout.indexOfChild(c19264110Ia) == -1) {
                arrayList.add(c19264110Ia);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C19264110Ia) it.next()).getTagInfo());
        }
        return arrayList2;
    }

    public final List<IdentityTagInfo> getShowTagsList() {
        FlexboxLayout flexboxLayout = this.b;
        if (flexboxLayout == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<C19264110Ia> list = this.a;
        ArrayList arrayList = new ArrayList();
        for (C19264110Ia c19264110Ia : list) {
            if (flexboxLayout.indexOfChild(c19264110Ia) != -1) {
                arrayList.add(c19264110Ia);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C19264110Ia) it.next()).getTagInfo());
        }
        return arrayList2;
    }

    public static String LIZIZ(IdentityTagInfo identityTagInfo) {
        boolean z;
        Map mapLIZ;
        String str;
        String mobParams = identityTagInfo.getMobParams();
        if (mobParams != null && mobParams.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (mapLIZ = C552101ym.LIZ(identityTagInfo.getMobParams())) == null || (str = (String) mapLIZ.get("link_type")) == null) {
            return "";
        }
        return str;
    }

    public final int LIZ(C19264110Ia c19264110Ia) {
        int marginStart;
        c19264110Ia.measure(0, 0);
        FlexboxLayout flexboxLayout = this.b;
        if (flexboxLayout == null) {
            return 0;
        }
        int childCount = flexboxLayout.getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(flexboxLayout, i2);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.measure(0, 0);
                int measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth();
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginStart = MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams) layoutParams);
                } else {
                    marginStart = 0;
                }
                i += measuredWidth + marginStart;
            }
        }
        return i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.identityTags.IdentityTagsLayout", "com_ss_android_ugc_aweme_profile_panda_identityTags_IdentityTagsLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJFF(PandaEventViewModel.PageVisibleChangedEvent pageVisibleChangedEvent) {
        Object next;
        String str;
        User user;
        String str2;
        int i;
        String uid;
        String uid2;
        Intrinsics.checkNotNullParameter(pageVisibleChangedEvent, "pageVisibleChangedEvent");
        boolean z = true;
        String str3 = "personal_homepage";
        if (PandaEventViewModel.PageVisibleChangedEvent.show_by_swip == pageVisibleChangedEvent) {
            C19293810Tl enterpriseTagComponent = getEnterpriseTagComponent();
            IdentityTagInfo identityTagInfo = this.g;
            if (!CollectionUtils.isEmpty(enterpriseTagComponent.LJII) && (user = enterpriseTagComponent.LIZIZ) != null && !TextUtils.isEmpty(user.getUid())) {
                if (identityTagInfo != null) {
                    boolean z2 = C19284110Ps.LIZ;
                    String action = identityTagInfo.getAction();
                    String action2 = identityTagInfo.getAction();
                    if (action2 == null) {
                        action2 = "";
                    }
                    String strLIZIZ = C19293810Tl.LIZIZ(action2);
                    User user2 = enterpriseTagComponent.LIZIZ;
                    if (user2 != null) {
                        uid2 = user2.getUid();
                    } else {
                        uid2 = null;
                    }
                    C19284110Ps.LIZIZ("mp_show", action, strLIZIZ, uid2);
                }
                if (C10W6.LJIL(enterpriseTagComponent.LIZIZ)) {
                    str2 = "personal_homepage";
                } else {
                    str2 = "others_homepage";
                }
                int size = ((ArrayList) enterpriseTagComponent.LJII).size();
                int i2 = 0;
                while (i2 < size) {
                    String str4 = (String) ((ArrayList) enterpriseTagComponent.LJII).get(i2);
                    String str5 = (String) ((ArrayList) enterpriseTagComponent.LJIIIIZZ).get(i2);
                    if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str5) && !enterpriseTagComponent.LJIIIZ.get(i2)) {
                        enterpriseTagComponent.LJIIIZ.put(i2, z);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_link", enterpriseTagComponent.LIZJ(str4, str5, str2).builder(), "com.ss.android.ugc.aweme.profile.panda.identityTags.EnterpriseIdentityTagComponent", "com.ss.android.ugc.aweme.profile.panda.identityTags.EnterpriseIdentityTagComponent", "mobTagShowWhenVisibleChange", "(Lcom/ss/android/ugc/aweme/profile/model/IdentityTagInfo;)V", "0");
                        if (TextUtils.equals(str4, "micro_app") || TextUtils.equals(str4, "micro_game")) {
                            String queryParameter = Uri.parse(str5).getQueryParameter(Constants.APP_ID);
                            IMiniAppService service = MiniAppServiceProxy.inst().getService();
                            if (TextUtils.equals(str4, "micro_app")) {
                                i = 1;
                            } else {
                                i = 2;
                            }
                            service.preloadMiniApp(queryParameter, i);
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("mp_id", queryParameter);
                            User user3 = enterpriseTagComponent.LIZIZ;
                            if (user3 != null) {
                                uid = user3.getUid();
                            } else {
                                uid = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("author_id", uid);
                            eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                            eventMapBuilderNewBuilder.appendParam("position", "elite");
                            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, com.ss.android.ugc.aweme.miniapp_api.model.Scene.COMPANY_PAGE);
                            eventMapBuilderNewBuilder.appendParam("_param_for_special", str4);
                            eventMapBuilderNewBuilder.appendParam("entrance_form", "solid_entrance");
                            eventMapBuilderNewBuilder.appendParam("enter_from_merge", str2);
                            eventMapBuilderNewBuilder.appendParam("enter_position", "elite");
                            eventMapBuilderNewBuilder.appendParam("launch_from", str2);
                            eventMapBuilderNewBuilder.appendParam("location", "elite");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.identityTags.EnterpriseIdentityTagComponent", "com.ss.android.ugc.aweme.profile.panda.identityTags.EnterpriseIdentityTagComponent", "mobTagShowWhenVisibleChange", "(Lcom/ss/android/ugc/aweme/profile/model/IdentityTagInfo;)V", "0");
                        }
                    }
                    i2++;
                    z = true;
                }
            }
        }
        if (PandaEventViewModel.PageVisibleChangedEvent.hide_by_swip == pageVisibleChangedEvent) {
            getEnterpriseTagComponent().LJIIIZ.clear();
        }
        if (!pageVisibleChangedEvent.isVisible()) {
            C19284110Ps.LIZIZ.clear();
            C19284110Ps.LIZ = false;
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.10Pr
            /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x0098  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00dd  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x00e7  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x011b  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x0178  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x018e  */
            /* JADX WARN: Removed duplicated region for block: B:67:0x01ab  */
            /* JADX WARN: Removed duplicated region for block: B:70:0x01b3  */
            /* JADX WARN: Removed duplicated region for block: B:75:0x01e1  */
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onGlobalLayout() {
                /*
                    Method dump skipped, instructions count: 484
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewTreeObserverOnGlobalLayoutListenerC19284010Pr.onGlobalLayout():void");
            }
        });
        C19294310Tq identityTagPageDurationComponent = getIdentityTagPageDurationComponent();
        String enterFrom = getEnterFrom();
        identityTagPageDurationComponent.getClass();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (identityTagPageDurationComponent.LIZ > 0 && identityTagPageDurationComponent.LIZIZ != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - identityTagPageDurationComponent.LIZ;
            IdentityTagInfo identityTagInfo2 = identityTagPageDurationComponent.LIZIZ;
            if (identityTagInfo2 != null) {
                boolean z3 = C19284110Ps.LIZ;
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_from", enterFrom);
                eventMapBuilderNewBuilder2.appendParam("tag_type", C19284110Ps.LIZ(identityTagInfo2));
                eventMapBuilderNewBuilder2.appendParam("tag_name", identityTagInfo2.getText());
                eventMapBuilderNewBuilder2.appendParam("tag_id", identityTagInfo2.getTagInfoType());
                if (identityTagInfo2.isFolded()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                eventMapBuilderNewBuilder2.appendParam("is_more_click", str);
                eventMapBuilderNewBuilder2.appendParam("stay_duration", jCurrentTimeMillis);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_tag_stay_duration", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.panda.identityTags.IdentityTagMobHelper", "com.ss.android.ugc.aweme.profile.panda.identityTags.IdentityTagMobHelper", "mobExpandPageStayDuration", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/IdentityTagInfo;J)V", "0");
            }
        }
        identityTagPageDurationComponent.LIZ = 0L;
        User user4 = this.e;
        if (user4 == null) {
            return;
        }
        C19294110To startAtlasTagComponent = getStartAtlasTagComponent();
        boolean zLJIL = C10W6.LJIL(user4);
        startAtlasTagComponent.getClass();
        List<IdentityTagInfo> identityTagList = user4.getIdentityTagList();
        if (identityTagList == null) {
            return;
        }
        Iterator<T> it = identityTagList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((IdentityTagInfo) next).getTagInfoType() == 12) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        IdentityTagInfo identityTagInfo3 = (IdentityTagInfo) next;
        if (identityTagInfo3 == null) {
            return;
        }
        if (zLJIL) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("author_id", user4.getUid());
            eventMapBuilder.appendParam("entrance_type", C19294110To.LIZ(identityTagInfo3));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_duanentrance_switch_self", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.identityTags.StartAtlasTagComponent", "com.ss.android.ugc.aweme.profile.panda.identityTags.StartAtlasTagComponent", "mobCooperationInfoShow", "(Lcom/ss/android/ugc/aweme/profile/model/User;Z)V", "0");
        } else {
            EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
            eventMapBuilder2.appendParam("visitor_id", AccountProxyService.userService().getCurUserId());
            eventMapBuilder2.appendParam("author_id", user4.getUid());
            eventMapBuilder2.appendParam("entrance_type", C19294110To.LIZ(identityTagInfo3));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_duanentrance_switch_client", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.profile.panda.identityTags.StartAtlasTagComponent", "com.ss.android.ugc.aweme.profile.panda.identityTags.StartAtlasTagComponent", "mobCooperationInfoShow", "(Lcom/ss/android/ugc/aweme/profile/model/User;Z)V", "0");
        }
        EventMapBuilder eventMapBuilder3 = new EventMapBuilder();
        if (!zLJIL) {
            str3 = "others_homepage";
        }
        eventMapBuilder3.appendParam("enter_from", str3);
        eventMapBuilder3.appendParam("link_type", C19294110To.LIZ(identityTagInfo3));
        eventMapBuilder3.appendParam("author_id", user4.getUid());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_link", eventMapBuilder3.builder(), "com.ss.android.ugc.aweme.profile.panda.identityTags.StartAtlasTagComponent", "com.ss.android.ugc.aweme.profile.panda.identityTags.StartAtlasTagComponent", "mobCooperationInfoShow", "(Lcom/ss/android/ugc/aweme/profile/model/User;Z)V", "0");
    }

    public final boolean LIZLLL(C19264110Ia c19264110Ia, boolean z) {
        int i;
        int measuredWidth;
        int iLIZ = LIZ(c19264110Ia);
        if (z) {
            DuxImageView duxImageView = this.c;
            if (duxImageView != null) {
                duxImageView.measure(0, 0);
            }
            DuxImageView duxImageView2 = this.c;
            if (duxImageView2 != null) {
                measuredWidth = duxImageView2.getMeasuredWidth();
            } else {
                measuredWidth = 0;
            }
            i = measuredWidth + this.j;
        } else {
            i = 0;
        }
        if (iLIZ + c19264110Ia.getMeasuredWidth() + this.j + i > getWidth()) {
            return false;
        }
        return true;
    }

    public final boolean LJ(C19264110Ia c19264110Ia, boolean z) {
        int i;
        int measuredWidth;
        int iLIZ = LIZ(c19264110Ia);
        DuxImageView duxImageView = this.c;
        if (duxImageView != null) {
            duxImageView.measure(0, 0);
        }
        if (z) {
            DuxImageView duxImageView2 = this.c;
            if (duxImageView2 != null) {
                measuredWidth = duxImageView2.getMeasuredWidth();
            } else {
                measuredWidth = 0;
            }
            i = measuredWidth + this.j;
        } else {
            i = 0;
        }
        if ((((c19264110Ia.getMeasuredWidth() + this.j) + i) + iLIZ) - this.i <= getWidth()) {
            return false;
        }
        this.i = iLIZ;
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IdentityTagsLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
        this.j = UnitUtils.dp2px(6.0d);
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(568));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(369));
        this.f11829m = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(570));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(567));
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(569));
        setOrientation(0);
        LinearLayout.inflate(context, R.layout.__res_0x7f0d2bd4, this);
        this.b = (FlexboxLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.i_t);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        DuxImageView duxImageView = new DuxImageView(context2, null, 6, 0);
        ProfileLargeFontModeUtil.LIZ.getClass();
        FlexboxLayout.LayoutParams layoutParams = new FlexboxLayout.LayoutParams(ProfileLargeFontModeUtil.LJIILIIL(12), ProfileLargeFontModeUtil.LJIILIIL(20));
        layoutParams.d = 2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
        C1008803qF.LIZ(duxImageView, R.drawable.__res_0x7f082acc, Integer.valueOf(R.color.__res_0x7f060187));
        duxImageView.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS50S0200000_38(duxImageView, this, 21));
        this.c = duxImageView;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:105|(1:120)(24:109|(1:111)(1:118)|112|(1:114)(1:117)|(2:249|119)|124|(1:126)(1:128)|127|251|129|(1:133)|134|(1:136)(1:163)|137|(1:139)(1:162)|140|(1:142)(1:161)|143|(5:145|(1:147)|148|(16:150|(1:152)(1:160)|153|(1:155)(1:159)|156|(2:158|164)|165|166|(1:170)(1:169)|171|172|(1:176)(1:175)|177|178|(1:182)(1:181)|183)|184)|187|(1:189)|190|(1:192)(1:195)|193)|123|124|(0)(0)|127|251|129|(10:131|133|134|(0)(0)|137|(0)(0)|140|(0)(0)|143|(0))(0)|187|(0)|190|(0)(0)|193) */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0429, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x042a, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.s.a.u.aw.pr.pan.identityTags.EnterpriseIdentityTagComponent", "aentitexp", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1);
     */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x031a A[Catch: JSONException -> 0x0429, TryCatch #1 {JSONException -> 0x0429, blocks: (B:129:0x02f1, B:131:0x0302, B:134:0x0311, B:136:0x031a, B:137:0x031e, B:139:0x032c, B:140:0x0330, B:142:0x0339, B:143:0x033d, B:145:0x035b, B:147:0x037e, B:148:0x0385, B:150:0x0389, B:152:0x0391, B:153:0x0393, B:155:0x039b, B:156:0x039d, B:165:0x03b0, B:171:0x03db, B:177:0x03e9, B:183:0x03f7, B:182:0x03f3, B:176:0x03e5, B:170:0x03d7, B:159:0x03a2, B:160:0x03a5, B:184:0x03fa), top: B:251:0x02f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x032c A[Catch: JSONException -> 0x0429, TryCatch #1 {JSONException -> 0x0429, blocks: (B:129:0x02f1, B:131:0x0302, B:134:0x0311, B:136:0x031a, B:137:0x031e, B:139:0x032c, B:140:0x0330, B:142:0x0339, B:143:0x033d, B:145:0x035b, B:147:0x037e, B:148:0x0385, B:150:0x0389, B:152:0x0391, B:153:0x0393, B:155:0x039b, B:156:0x039d, B:165:0x03b0, B:171:0x03db, B:177:0x03e9, B:183:0x03f7, B:182:0x03f3, B:176:0x03e5, B:170:0x03d7, B:159:0x03a2, B:160:0x03a5, B:184:0x03fa), top: B:251:0x02f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0339 A[Catch: JSONException -> 0x0429, TryCatch #1 {JSONException -> 0x0429, blocks: (B:129:0x02f1, B:131:0x0302, B:134:0x0311, B:136:0x031a, B:137:0x031e, B:139:0x032c, B:140:0x0330, B:142:0x0339, B:143:0x033d, B:145:0x035b, B:147:0x037e, B:148:0x0385, B:150:0x0389, B:152:0x0391, B:153:0x0393, B:155:0x039b, B:156:0x039d, B:165:0x03b0, B:171:0x03db, B:177:0x03e9, B:183:0x03f7, B:182:0x03f3, B:176:0x03e5, B:170:0x03d7, B:159:0x03a2, B:160:0x03a5, B:184:0x03fa), top: B:251:0x02f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x035b A[Catch: JSONException -> 0x0429, TryCatch #1 {JSONException -> 0x0429, blocks: (B:129:0x02f1, B:131:0x0302, B:134:0x0311, B:136:0x031a, B:137:0x031e, B:139:0x032c, B:140:0x0330, B:142:0x0339, B:143:0x033d, B:145:0x035b, B:147:0x037e, B:148:0x0385, B:150:0x0389, B:152:0x0391, B:153:0x0393, B:155:0x039b, B:156:0x039d, B:165:0x03b0, B:171:0x03db, B:177:0x03e9, B:183:0x03f7, B:182:0x03f3, B:176:0x03e5, B:170:0x03d7, B:159:0x03a2, B:160:0x03a5, B:184:0x03fa), top: B:251:0x02f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x016f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.view.View r24, com.ss.android.ugc.aweme.profile.model.IdentityTagInfo r25) {
        /*
            Method dump skipped, instructions count: 1562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.identityTags.IdentityTagsLayout.LIZJ(android.view.View, com.ss.android.ugc.aweme.profile.model.IdentityTagInfo):void");
    }

    public final void LJI(final User user, final C19348710g6 c19348710g6, final Aweme aweme, final String previousPage, final String enterFrom) {
        boolean z;
        String pkgName;
        String appName;
        String backgroundColorLight;
        String iconUrlLight;
        CenterImageSpan defaultCenterImageSpan;
        String textColorLight;
        String iconUrlLight2;
        OfflineInfo.Content content;
        String iconUrlLight3;
        String uid;
        String str;
        String requestId;
        Long lValueOf;
        String authorUid;
        String str2;
        String str3;
        int i;
        String uid2;
        String uid3;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        setVisibility(8);
        if (user == null) {
            return;
        }
        this.e = user;
        this.f = aweme;
        this.g = null;
        List<IdentityTagInfo> identityTagList = user.getIdentityTagList();
        if (identityTagList == null) {
            return;
        }
        C19293810Tl enterpriseTagComponent = getEnterpriseTagComponent();
        final Context context = getContext();
        new Object(context, user, aweme, c19348710g6, enterFrom, previousPage) { // from class: X.0cqy
            public final Context LIZ;
            public final User LIZIZ;
            public final Aweme LIZJ;
            public final C19348710g6 LIZLLL;
            public final String LJ;
            public final String LJFF;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C1032010cqy)) {
                    return false;
                }
                C1032010cqy c1032010cqy = (C1032010cqy) obj;
                return Intrinsics.areEqual(this.LIZ, c1032010cqy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1032010cqy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1032010cqy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1032010cqy.LIZLLL) && Intrinsics.areEqual(this.LJ, c1032010cqy.LJ) && Intrinsics.areEqual(this.LJFF, c1032010cqy.LJFF);
            }

            public final int hashCode() {
                Context context2 = this.LIZ;
                int iHashCode = (context2 == null ? 0 : context2.hashCode()) * 31;
                User user2 = this.LIZIZ;
                int iHashCode2 = (iHashCode + (user2 == null ? 0 : user2.hashCode())) * 31;
                Aweme aweme2 = this.LIZJ;
                int iHashCode3 = (iHashCode2 + (aweme2 == null ? 0 : aweme2.hashCode())) * 31;
                C19348710g6 c19348710g62 = this.LIZLLL;
                int iHashCode4 = (iHashCode3 + (c19348710g62 == null ? 0 : c19348710g62.hashCode())) * 31;
                String str4 = this.LJ;
                int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.LJFF;
                return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EnterpriseIdentityTagParams(context=");
                sb.append(this.LIZ);
                sb.append(", user=");
                sb.append(this.LIZIZ);
                sb.append(", aweme=");
                sb.append(this.LIZJ);
                sb.append(", userProfileData=");
                sb.append(this.LIZLLL);
                sb.append(", enterFrom=");
                sb.append(this.LJ);
                sb.append(", previousPage=");
                sb.append(this.LJFF);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                this.LIZ = context;
                this.LIZIZ = user;
                this.LIZJ = aweme;
                this.LIZLLL = c19348710g6;
                this.LJ = enterFrom;
                this.LJFF = previousPage;
            }
        };
        enterpriseTagComponent.getClass();
        enterpriseTagComponent.LJI = context;
        enterpriseTagComponent.LIZIZ = user;
        enterpriseTagComponent.LIZJ = aweme;
        enterpriseTagComponent.LIZLLL = c19348710g6;
        enterpriseTagComponent.LJ = enterFrom;
        enterpriseTagComponent.LJFF = previousPage;
        getSocialTagComponent().LIZ = getContext();
        C19294110To startAtlasTagComponent = getStartAtlasTagComponent();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        startAtlasTagComponent.getClass();
        startAtlasTagComponent.LIZ = context2;
        C19294710Tu endorsementTagComponent = getEndorsementTagComponent();
        Intrinsics.checkNotNullExpressionValue(getContext(), "getContext(...)");
        endorsementTagComponent.getClass();
        int i2 = 17;
        int i3 = 0;
        int i4 = 2;
        int i5 = 1;
        if (C1975207hj.LIZ(aweme)) {
            getEnterpriseTagComponent().getClass();
            if (aweme != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                int profileReplaceLabel = awemeRawAdLIZIZ3.getProfileReplaceLabel();
                if (profileReplaceLabel != 1) {
                    if (profileReplaceLabel == 2) {
                        if (identityTagList.isEmpty()) {
                            identityTagList.add(C19293810Tl.LIZLLL(awemeRawAdLIZIZ3));
                        } else if (identityTagList.size() == 1) {
                            IdentityTagInfo identityTagInfo = identityTagList.get(0);
                            if (identityTagInfo != null && 17 == identityTagInfo.getTagInfoType()) {
                                identityTagList.set(0, C19293810Tl.LIZLLL(awemeRawAdLIZIZ3));
                            } else {
                                identityTagList.add(0, C19293810Tl.LIZLLL(awemeRawAdLIZIZ3));
                            }
                        } else {
                            int size = identityTagList.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 >= size) {
                                    break;
                                }
                                IdentityTagInfo identityTagInfo2 = identityTagList.get(i6);
                                if (identityTagInfo2 != null && 17 == identityTagInfo2.getTagInfoType()) {
                                    identityTagList.set(i6, C19293810Tl.LIZLLL(awemeRawAdLIZIZ3));
                                    break;
                                }
                                i6++;
                            }
                        }
                    }
                } else if (identityTagList.isEmpty()) {
                    IdentityTagInfo identityTagInfoLJFF = C19293810Tl.LJFF(awemeRawAdLIZIZ3);
                    if (identityTagInfoLJFF != null) {
                        identityTagList.add(identityTagInfoLJFF);
                    }
                } else if (identityTagList.size() == 1) {
                    if (identityTagList.get(0).getTagInfoType() == 8) {
                        if (!TextUtils.isEmpty(awemeRawAdLIZIZ3.getMicroAppUrl())) {
                            identityTagList.add(0, C19293810Tl.LJ(awemeRawAdLIZIZ3));
                        } else if (!TextUtils.isEmpty(awemeRawAdLIZIZ3.getWebUrl())) {
                            identityTagList.set(0, C19293810Tl.LJI(awemeRawAdLIZIZ3));
                        }
                    } else {
                        IdentityTagInfo identityTagInfoLJFF2 = C19293810Tl.LJFF(awemeRawAdLIZIZ3);
                        if (identityTagInfoLJFF2 != null) {
                            identityTagList.add(0, identityTagInfoLJFF2);
                        }
                    }
                } else {
                    int size2 = identityTagList.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        if (identityTagList.get(i7).getTagInfoType() == 8 && !TextUtils.isEmpty(awemeRawAdLIZIZ3.getWebUrl())) {
                            identityTagList.set(i7, C19293810Tl.LJI(awemeRawAdLIZIZ3));
                        }
                    }
                }
            }
        }
        if (C410370FwG.LIZ(identityTagList)) {
            return;
        }
        setVisibility(0);
        List<C19264110Ia> list = this.a;
        ((ArrayList) list).removeAll(list);
        int size3 = identityTagList.size();
        int i8 = 0;
        while (i8 < size3) {
            List<C19264110Ia> list2 = this.a;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            ((ArrayList) list2).add(new C19264110Ia(context3));
            final IdentityTagInfo identityTagInfo3 = identityTagList.get(i8);
            final C19264110Ia c19264110Ia = (C19264110Ia) ((ArrayList) this.a).get(i8);
            c19264110Ia.setVisibility(i3);
            OfflineInfo.Content content2 = identityTagInfo3.getContent();
            if (content2 != null && content2.getNeedQueryPkgInfo()) {
                z = true;
            } else {
                z = false;
            }
            Aweme aweme2 = this.f;
            String str4 = "";
            if (C1975207hj.LIZ(aweme2) && aweme2 != null && (((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && awemeRawAdLIZIZ.getProfileReplaceLabel() == i5) || ((awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && awemeRawAdLIZIZ2.getProfileReplaceLabel() == i4))) {
                AdDownloadModel adDownloadModelCreateDownloadModel = AppDownloadServiceDelegate.LJIIL().getDownloadDepend().createDownloadModel(getContext(), AwemeRawAdExtensions.LIZIZ(aweme2));
                this.h = adDownloadModelCreateDownloadModel;
                if (adDownloadModelCreateDownloadModel instanceof AdDownloadModel) {
                    Intrinsics.checkNotNull(adDownloadModelCreateDownloadModel, "null cannot be cast to non-null type com.ss.android.downloadad.api.download.AdDownloadModel");
                    adDownloadModelCreateDownloadModel.setSdkMonitorScene("enterprise_transform");
                }
                AppDownloadServiceDelegate.LJIIL().LJIIJ().bind(getContext(), i3, null, this.h);
            } else if (identityTagInfo3.getTagInfoType() == i2 && !z && content2 != null && !content2.getNeedQueryPkgInfo()) {
                if (TextUtils.isEmpty(content2.getPkgName()) || (pkgName = content2.getPkgName()) == null) {
                    pkgName = "";
                }
                if (TextUtils.isEmpty(content2.getAppName()) || (appName = content2.getAppName()) == null) {
                    appName = "";
                }
                this.h = C19306110Ye.LIZ(this.e, identityTagInfo3.getAction(), pkgName, appName);
                AppDownloadServiceDelegate.LJIIL().LJIIJ().bind(getContext(), i3, null, this.h);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[label] ");
            sb.append(identityTagInfo3.getText());
            SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
            if (TiktokSkinHelper.isNightMode()) {
                backgroundColorLight = identityTagInfo3.getBackgroundColorDark();
            } else {
                backgroundColorLight = identityTagInfo3.getBackgroundColorLight();
            }
            boolean zIsEmpty = TextUtils.isEmpty(backgroundColorLight);
            String str5 = ProfileManager.VERSION;
            if (!zIsEmpty) {
                try {
                    c19264110Ia.setTextBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(backgroundColorLight));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.identityTags.IdentityTagsLayout", "setCommonBgColor", "java/lang/Exception", ProfileManager.VERSION);
                    PandaLog.LIZJ("IdentityTagsLayout", "setCommonTextBgColor error", e);
                }
            } else {
                c19264110Ia.setTextBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.BGInput));
            }
            String linkType = LIZIZ(identityTagInfo3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c19264110Ia, new ACListenerS50S0200000_38(this, identityTagInfo3, 22));
            if (TiktokSkinHelper.isNightMode()) {
                iconUrlLight = identityTagInfo3.getIconUrlDark();
            } else {
                iconUrlLight = identityTagInfo3.getIconUrlLight();
            }
            if (!TextUtils.isEmpty(iconUrlLight)) {
                defaultCenterImageSpan = getDefaultCenterImageSpan();
            } else {
                defaultCenterImageSpan = null;
            }
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060198);
            if (TiktokSkinHelper.isNightMode()) {
                textColorLight = identityTagInfo3.getTextColorDark();
            } else {
                textColorLight = identityTagInfo3.getTextColorLight();
            }
            if (!TextUtils.isEmpty(textColorLight)) {
                try {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColorLight);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.pan.identityTags.IdentityTagsLayout", "getCommonTextColor", "java/lang/Exception", ProfileManager.VERSION);
                    PandaLog.LIZJ("IdentityTagsLayout", "setCommonTextBgColor error", e2);
                }
            }
            c19264110Ia.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            if (C1920330zxk.LIZ(identityTagInfo3)) {
                C19293810Tl enterpriseTagComponent2 = getEnterpriseTagComponent();
                enterpriseTagComponent2.getClass();
                Intrinsics.checkNotNullParameter(linkType, "linkType");
                String action = identityTagInfo3.getAction();
                if (action == null) {
                    action = "";
                }
                User user2 = enterpriseTagComponent2.LIZIZ;
                if (user2 != null) {
                    uid = user2.getUid();
                } else {
                    uid = null;
                }
                if (!TextUtils.isEmpty(uid) && !enterpriseTagComponent2.LJIIIZ.get(i8)) {
                    ((ArrayList) enterpriseTagComponent2.LJII).add(linkType);
                    ((ArrayList) enterpriseTagComponent2.LJIIIIZZ).add(action);
                    enterpriseTagComponent2.LJIIIZ.put(i8, true);
                    if (C10W6.LJIL(enterpriseTagComponent2.LIZIZ)) {
                        str = "personal_homepage";
                    } else {
                        str = "others_homepage";
                    }
                    Room roomLJII = LiveAdOuterService.LJIIL().LJII();
                    EventMapBuilder eventMapBuilderLIZJ = enterpriseTagComponent2.LIZJ(linkType, action, str);
                    Aweme aweme3 = enterpriseTagComponent2.LIZJ;
                    if (aweme3 == null || (requestId = aweme3.getRequestId()) == null) {
                        requestId = "";
                    }
                    eventMapBuilderLIZJ.appendParam("request_id", requestId);
                    if (roomLJII == null) {
                        lValueOf = "";
                    } else {
                        lValueOf = Long.valueOf(roomLJII.getId());
                    }
                    eventMapBuilderLIZJ.appendParam("room_id", lValueOf);
                    eventMapBuilderLIZJ.appendParam("enter_from_merge", str);
                    Aweme aweme4 = enterpriseTagComponent2.LIZJ;
                    if (aweme4 == null || (authorUid = aweme4.getAuthorUid()) == null) {
                        authorUid = "";
                    }
                    eventMapBuilderLIZJ.appendParam("anchor_id", authorUid);
                    eventMapBuilderLIZJ.appendParam("role_id", EnterpriseServiceImpl.LJJJJLL().LIZJ(enterpriseTagComponent2.LIZIZ));
                    if (!C10W6.LJIIJJI(enterpriseTagComponent2.LIZIZ)) {
                        str2 = "0";
                    } else {
                        str2 = ProfileManager.VERSION;
                    }
                    eventMapBuilderLIZJ.appendParam("is_enterprise", str2);
                    if (!EnterpriseServiceImpl.LJJJJLL().LIZ(enterpriseTagComponent2.LIZIZ, "Employee")) {
                        str5 = "0";
                    }
                    eventMapBuilderLIZJ.appendParam("is_employee", str5);
                    Aweme aweme5 = enterpriseTagComponent2.LIZJ;
                    if (aweme5 != null && aweme5.getLiveRoom() != null) {
                        str3 = "live";
                    } else {
                        str3 = UGCMonitor.TYPE_VIDEO;
                    }
                    eventMapBuilderLIZJ.appendParam("scene_channel", str3);
                    eventMapBuilderLIZJ.appendParam("info_type", identityTagInfo3.getTagInfoType());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("show_link", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.profile.panda.identityTags.EnterpriseIdentityTagComponent", "com.ss.android.ugc.aweme.profile.panda.identityTags.EnterpriseIdentityTagComponent", "mobTagShow", "(ILcom/ss/android/ugc/aweme/profile/model/IdentityTagInfo;Ljava/lang/String;)V", "0");
                    if (TextUtils.equals(linkType, "micro_app") || TextUtils.equals(linkType, "micro_game")) {
                        String queryParameter = Uri.parse(action).getQueryParameter(Constants.APP_ID);
                        IMiniAppService service = MiniAppServiceProxy.inst().getService();
                        if (TextUtils.equals(linkType, "micro_app")) {
                            i = 1;
                        } else {
                            i = 2;
                        }
                        service.preloadMiniApp(queryParameter, i);
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("mp_id", queryParameter);
                        User user3 = enterpriseTagComponent2.LIZIZ;
                        if (user3 != null) {
                            uid2 = user3.getUid();
                        } else {
                            uid2 = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("author_id", uid2);
                        eventMapBuilderNewBuilder.appendParam("enter_from", str);
                        eventMapBuilderNewBuilder.appendParam("position", "elite");
                        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, com.ss.android.ugc.aweme.miniapp_api.model.Scene.COMPANY_PAGE);
                        eventMapBuilderNewBuilder.appendParam("_param_for_special", linkType);
                        eventMapBuilderNewBuilder.appendParam("entrance_form", "solid_entrance");
                        eventMapBuilderNewBuilder.appendParam("enter_from_merge", str);
                        eventMapBuilderNewBuilder.appendParam("enter_position", "elite");
                        eventMapBuilderNewBuilder.appendParam("launch_from", str);
                        eventMapBuilderNewBuilder.appendParam("location", "elite");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.identityTags.EnterpriseIdentityTagComponent", "com.ss.android.ugc.aweme.profile.panda.identityTags.EnterpriseIdentityTagComponent", "mobMicroAppOrGameShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
                    }
                    OfflineInfo.Content content3 = identityTagInfo3.getContent();
                    if (identityTagInfo3.getTagInfoType() == 17 && content3 != null) {
                        if (content3.getType() == 2) {
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("e_profile_download_game_station_show", C19293810Tl.LIZ(enterpriseTagComponent2.LIZJ, enterpriseTagComponent2.LIZIZ).builder(), "com.ss.android.ugc.aweme.profile.panda.identityTags.EnterpriseIdentityTagComponent", "com.ss.android.ugc.aweme.profile.panda.identityTags.EnterpriseIdentityTagComponent", "mobDownloadLinkShow", "(Lcom/ss/android/ugc/aweme/profile/model/IdentityTagInfo;Ljava/lang/String;)V", "0");
                            boolean z2 = C19284110Ps.LIZ;
                            String strLIZIZ = C19293810Tl.LIZIZ(action);
                            User user4 = enterpriseTagComponent2.LIZIZ;
                            if (user4 != null) {
                                uid3 = user4.getUid();
                            } else {
                                uid3 = null;
                            }
                            C19284110Ps.LIZIZ("mp_show", action, strLIZIZ, uid3);
                        } else {
                            EventMapBuilder eventMapBuilderLIZ = C19293810Tl.LIZ(enterpriseTagComponent2.LIZJ, enterpriseTagComponent2.LIZIZ);
                            eventMapBuilderLIZ.appendParam("app_management_center", content3.getNeedQueryPkgInfo() ? 1 : 0);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("e_profile_download_app_show", eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.profile.panda.identityTags.EnterpriseIdentityTagComponent", "com.ss.android.ugc.aweme.profile.panda.identityTags.EnterpriseIdentityTagComponent", "mobDownloadLinkShow", "(Lcom/ss/android/ugc/aweme/profile/model/IdentityTagInfo;Ljava/lang/String;)V", "0");
                        }
                    }
                }
            }
            if (defaultCenterImageSpan != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, defaultCenterImageSpan, 0, 7, 17);
                c19264110Ia.setText(spannableString);
            } else {
                c19264110Ia.setText(identityTagInfo3.getText());
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(identityTagInfo3.getText());
            sb2.append(getContext().getString(R.string.__res_0x7f116d4a));
            c19264110Ia.setContentDescription(StringBuilderCache.release(sb2));
            User user5 = this.e;
            if (user5 != null) {
                C0LM9 socialTagComponent = getSocialTagComponent();
                int tagInfoType = identityTagInfo3.getTagInfoType();
                socialTagComponent.getClass();
                if (tagInfoType == 1) {
                    int gender = user5.getGender();
                    if (gender != 1) {
                        if (gender == 2) {
                            str4 = "女";
                        }
                    } else {
                        str4 = "男";
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(str4);
                    sb3.append((Object) c19264110Ia.getText());
                    c19264110Ia.setContentDescription(StringBuilderCache.release(sb3));
                }
            }
            getEndorsementTagComponent().getClass();
            ViewCompat.setAccessibilityDelegate(c19264110Ia, new AccessibilityDelegateCompat() { // from class: X.107x
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    String text = identityTagInfo3.getText();
                    if (!TextUtils.isEmpty(identityTagInfo3.getAction())) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(text);
                        sb4.append("按钮");
                        text = StringBuilderCache.release(sb4);
                    }
                    info.setContentDescription(text);
                }
            });
            c19264110Ia.setTagInfo(identityTagInfo3);
            if (TiktokSkinHelper.isNightMode()) {
                iconUrlLight2 = identityTagInfo3.getIconUrlDark();
            } else {
                iconUrlLight2 = identityTagInfo3.getIconUrlLight();
            }
            if (!TextUtils.isEmpty(iconUrlLight2)) {
                final Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                if (TiktokSkinHelper.isNightMode()) {
                    iconUrlLight3 = identityTagInfo3.getIconUrlDark();
                } else {
                    iconUrlLight3 = identityTagInfo3.getIconUrlLight();
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(Uri.parse(iconUrlLight3));
                lightenImageRequestBuilderLIZJ.with(applicationContext);
                lightenImageRequestBuilderLIZJ.resize(PandaViewUtils.LJIIL(12.0f), PandaViewUtils.LJIIL(12.0f));
                lightenImageRequestBuilderLIZJ.loadBitmap(new DummyImageLoadListener() { // from class: X.10Jz
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                        PandaLog.LIZJ("IdentityTagHelper", "loadCenterImageFromServer error: ", th);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        if (bitmap == null) {
                            return;
                        }
                        PandaLog.LIZLLL("IdentityTagHelper", "loadCenterImageFromServer success");
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(applicationContext.getResources(), bitmap);
                        ProfileLargeFontModeUtil.LIZ.getClass();
                        bitmapDrawable.setBounds(0, 0, ProfileLargeFontModeUtil.LJIILIIL(12), ProfileLargeFontModeUtil.LJIILIIL(12));
                        CenterImageSpan centerImageSpan = new CenterImageSpan(bitmapDrawable);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("[label] ");
                        sb4.append(identityTagInfo3.getText());
                        SpannableString spannableString2 = new SpannableString(StringBuilderCache.release(sb4));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString2, centerImageSpan, 0, 7, 17);
                        c19264110Ia.setText(spannableString2);
                    }
                });
            }
            i2 = 17;
            if (identityTagInfo3.getTagInfoType() == 17 && (content = identityTagInfo3.getContent()) != null && content.getType() == 2) {
                this.g = identityTagInfo3;
            }
            i8++;
            i5 = 1;
            i4 = 2;
            i3 = 0;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.10Pq
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                int iNextIndex;
                int iNextIndex2;
                boolean z3;
                int iDp2px;
                boolean z4;
                int iDp2px2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
                IdentityTagsLayout identityTagsLayout = this.a;
                FlexboxLayout flexboxLayout = identityTagsLayout.b;
                if (flexboxLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(flexboxLayout);
                    identityTagsLayout.i = 0;
                    DuxImageView duxImageView = identityTagsLayout.c;
                    if (duxImageView != null) {
                        duxImageView.setVisibility(8);
                    }
                    ArrayList arrayList = (ArrayList) identityTagsLayout.a;
                    ListIterator listIterator = arrayList.listIterator(arrayList.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            if (((C19264110Ia) listIterator.previous()).getTagInfo().getForceShow()) {
                                iNextIndex = listIterator.nextIndex();
                                break;
                            }
                        } else {
                            iNextIndex = -1;
                            break;
                        }
                    }
                    for (int i9 = 0; i9 < iNextIndex; i9++) {
                        ((C19264110Ia) ((ArrayList) identityTagsLayout.a).get(i9)).getTagInfo().setForceShow(true);
                    }
                    List<C19264110Ia> list3 = identityTagsLayout.a;
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = ((ArrayList) list3).iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (((C19264110Ia) next).getTagInfo().getForceShow()) {
                            arrayList2.add(next);
                        }
                    }
                    List<C19264110Ia> list4 = identityTagsLayout.a;
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = ((ArrayList) list4).iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        if (!((C19264110Ia) next2).getTagInfo().getForceShow()) {
                            arrayList3.add(next2);
                        }
                    }
                    ArrayList arrayList4 = (ArrayList) identityTagsLayout.a;
                    ListIterator listIterator2 = arrayList4.listIterator(arrayList4.size());
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            if (((C19264110Ia) listIterator2.previous()).getTagInfo().getForceShow()) {
                                iNextIndex2 = listIterator2.nextIndex();
                                break;
                            }
                        } else {
                            iNextIndex2 = -1;
                            break;
                        }
                    }
                    int size4 = arrayList2.size();
                    boolean z5 = false;
                    for (int i10 = 0; i10 < size4; i10++) {
                        C19264110Ia c19264110Ia2 = (C19264110Ia) arrayList2.get(i10);
                        if (i10 == iNextIndex2 && (!arrayList3.isEmpty())) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (identityTagsLayout.LJ(c19264110Ia2, z4)) {
                            FlexboxLayout flexboxLayout2 = identityTagsLayout.b;
                            if (flexboxLayout2 != null) {
                                flexboxLayout2.addView(c19264110Ia2);
                            }
                            ViewGroup.LayoutParams layoutParams = c19264110Ia2.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.google.android.flexbox.FlexboxLayout.LayoutParams");
                            FlexboxLayout.LayoutParams layoutParams2 = (FlexboxLayout.LayoutParams) layoutParams;
                            layoutParams2.j = true;
                            layoutParams2.setMargins(0, UnitUtils.dp2px(6.0d), 0, 0);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c19264110Ia2, layoutParams2);
                            z5 = true;
                        } else {
                            FlexboxLayout flexboxLayout3 = identityTagsLayout.b;
                            if (flexboxLayout3 != null) {
                                flexboxLayout3.addView(c19264110Ia2);
                            }
                            if (i10 > 0) {
                                if (z5) {
                                    iDp2px2 = UnitUtils.dp2px(6.0d);
                                } else {
                                    iDp2px2 = 0;
                                }
                                UnitExtensionKt.setMargins(c19264110Ia2, identityTagsLayout.j, iDp2px2, 0, 0);
                            }
                        }
                    }
                    int size5 = arrayList3.size();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= size5) {
                            break;
                        }
                        C19264110Ia c19264110Ia3 = (C19264110Ia) arrayList3.get(i11);
                        if (i11 != arrayList3.size() - 1) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (identityTagsLayout.LIZLLL(c19264110Ia3, z3)) {
                            FlexboxLayout flexboxLayout4 = identityTagsLayout.b;
                            if (flexboxLayout4 != null) {
                                flexboxLayout4.addView(c19264110Ia3);
                            }
                            FlexboxLayout flexboxLayout5 = identityTagsLayout.b;
                            if (flexboxLayout5 != null && flexboxLayout5.getChildCount() > 1) {
                                UnitExtensionKt.setMargins(c19264110Ia3, identityTagsLayout.j, 0, 0, 0);
                            }
                            i11++;
                        } else {
                            FlexboxLayout flexboxLayout6 = identityTagsLayout.b;
                            if (flexboxLayout6 != null) {
                                flexboxLayout6.addView(identityTagsLayout.c);
                            }
                            DuxImageView duxImageView2 = identityTagsLayout.c;
                            if (duxImageView2 != null) {
                                int i12 = identityTagsLayout.j;
                                if (z5) {
                                    iDp2px = UnitUtils.dp2px(6.0d);
                                } else {
                                    iDp2px = 0;
                                }
                                UnitExtensionKt.setMargins(duxImageView2, i12, iDp2px, 0, 0);
                            }
                            DuxImageView duxImageView3 = identityTagsLayout.c;
                            if (duxImageView3 != null) {
                                duxImageView3.setVisibility(0);
                            }
                        }
                    }
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        C19264110Ia c19264110Ia4 = (C19264110Ia) it3.next();
                        FlexboxLayout flexboxLayout7 = identityTagsLayout.b;
                        if (flexboxLayout7 == null || flexboxLayout7.indexOfChild(c19264110Ia4) == -1) {
                            c19264110Ia4.getTagInfo().setFolded(true);
                        }
                    }
                }
                this.a.requestLayout();
            }
        });
    }
}

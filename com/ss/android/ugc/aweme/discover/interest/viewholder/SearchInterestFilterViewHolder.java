package com.ss.android.ugc.aweme.discover.interest.viewholder;

import X.AbstractC1184630gp8;
import X.C0YQD;
import X.C0ZHL;
import X.C1071180ds9;
import X.C1193700h3l;
import X.C407700Frx;
import X.C435201fv;
import X.C850710XIs;
import X.C874120YAt;
import X.RunnableC1193720h3n;
import Y.ACListenerS39S0200000_26;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS164S0100000_26;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.graphics.drawable.Animatable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.interest.viewholder.SearchInterestFilterViewHolder;
import com.ss.android.ugc.aweme.discover.interest.viewmodel.SearchInterestChannelViewModel;
import com.ss.android.ugc.aweme.helper.immersive.SearchImmersiveHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.renderpipeline.ICardLocationHelper;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS963S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class SearchInterestFilterViewHolder extends AbsSearchViewHolder {
    public static final /* synthetic */ int I = 0;
    public final SearchInterestChannelViewModel A;
    public boolean B;
    public final SearchImmersiveHelper C;
    public ItemMobParam D;
    public ICardLocationHelper E;
    public final Function0<Unit> F;
    public final Function2<Boolean, FeedModel, Unit> G;
    public final RunnableC1193720h3n H;
    public final C1193700h3l h;
    public final C1193700h3l i;
    public final LinearLayout j;
    public final List<CircleImageView> k;
    public final List<List<List<Animator>>> l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<Integer, Integer> f9402m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9403t;
    public float u;
    public C407700Frx v;
    public final List<User> w;
    public final Set<String> x;
    public JSONObject y;
    public final C0ZHL z;

    public final void v2() {
        int i = 0;
        this.f9403t = false;
        if (this.r != 0) {
            for (List<List<Animator>> list : this.l) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                List<List<Animator>> list2 = list;
                Integer num = (Integer) ((LinkedHashMap) this.f9402m).get(Integer.valueOf(i));
                if (num != null) {
                    list2.get(this.n).get(num.intValue()).pause();
                }
                i = i2;
            }
        }
    }

    public final void z2() {
        C435201fv c435201fv;
        List<C435201fv> listLIZ;
        List<C435201fv> listLIZ2;
        if (this.B) {
            View view = this.itemView;
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.BGPrimary));
            this.j.setVisibility(4);
            SearchImmersiveHelper searchImmersiveHelper = this.C;
            if (searchImmersiveHelper != null) {
                searchImmersiveHelper.ql1(true);
            }
            this.f9403t = false;
        } else {
            this.itemView.setBackgroundColor(0);
            this.j.setVisibility(0);
            SearchImmersiveHelper searchImmersiveHelper2 = this.C;
            if (searchImmersiveHelper2 != null) {
                searchImmersiveHelper2.ql1(false);
            }
            this.f9403t = true;
            if (this.r == 0) {
                ThreadUtils.LIZJ(1000L, this.H);
            }
        }
        C1193700h3l c1193700h3l = this.h;
        C407700Frx c407700Frx = this.v;
        C435201fv c435201fv2 = null;
        if (c407700Frx != null && (listLIZ2 = c407700Frx.LIZ()) != null) {
            c435201fv = (C435201fv) CollectionsKt___CollectionsKt.getOrNull(listLIZ2, 0);
        } else {
            c435201fv = null;
        }
        t2(c1193700h3l, c435201fv);
        C1193700h3l c1193700h3l2 = this.i;
        C407700Frx c407700Frx2 = this.v;
        if (c407700Frx2 != null && (listLIZ = c407700Frx2.LIZ()) != null) {
            c435201fv2 = (C435201fv) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 1);
        }
        t2(c1193700h3l2, c435201fv2);
    }

    public final void x2() {
        Integer numValueOf;
        String str;
        String str2;
        String strOptString;
        Integer numValueOf2;
        String str3;
        String str4;
        String strOptString2;
        SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(this.D);
        ItemMobParam itemMobParam = this.D;
        String strYk1 = null;
        if (itemMobParam != null) {
            numValueOf = Integer.valueOf(itemMobParam.LJIIZILJ);
        } else {
            numValueOf = null;
        }
        searchResultClickMobEvent.LJLJL(numValueOf);
        searchResultClickMobEvent.LJZI("click_tab");
        ItemMobParam itemMobParam2 = this.D;
        if (itemMobParam2 != null) {
            str = itemMobParam2.LJII;
        } else {
            str = null;
        }
        searchResultClickMobEvent.LJJIJIIJI(str);
        ItemMobParam itemMobParam3 = this.D;
        if (itemMobParam3 != null) {
            str2 = itemMobParam3.LJIILJJIL;
        } else {
            str2 = null;
        }
        searchResultClickMobEvent.LJJLIIIJ(str2);
        searchResultClickMobEvent.LJLLI(ProfileManager.VERSION);
        JSONObject jSONObject = this.y;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("search_result_id");
        } else {
            strOptString = null;
        }
        searchResultClickMobEvent.LJLLILLLL(strOptString);
        searchResultClickMobEvent.LJLLJ("challenge_tab");
        ItemMobParam itemMobParam4 = this.D;
        if (itemMobParam4 != null) {
            numValueOf2 = Integer.valueOf(itemMobParam4.LJIIZILJ);
        } else {
            numValueOf2 = null;
        }
        searchResultClickMobEvent.LJJLIIJ(numValueOf2);
        ItemMobParam itemMobParam5 = this.D;
        if (itemMobParam5 != null) {
            str3 = itemMobParam5.LJIIL;
        } else {
            str3 = null;
        }
        searchResultClickMobEvent.LJJLL(str3);
        ItemMobParam itemMobParam6 = this.D;
        if (itemMobParam6 != null) {
            str4 = itemMobParam6.LJFF;
        } else {
            str4 = null;
        }
        searchResultClickMobEvent.LJJZ(str4);
        JSONObject jSONObject2 = this.y;
        if (jSONObject2 != null) {
            strOptString2 = jSONObject2.optString("search_result_id");
        } else {
            strOptString2 = null;
        }
        searchResultClickMobEvent.LJLI(strOptString2);
        SearchInterestChannelViewModel searchInterestChannelViewModel = this.A;
        if (searchInterestChannelViewModel != null) {
            strYk1 = searchInterestChannelViewModel.Yk1();
        }
        searchResultClickMobEvent.LJJI("tab_name", strYk1);
        Intrinsics.checkNotNull(searchResultClickMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent");
        searchResultClickMobEvent.LJZ("douyin_new_challenge_total");
        searchResultClickMobEvent.post();
    }

    public final void s2(final CircleImageView circleImageView) {
        if (circleImageView == null) {
            return;
        }
        if (((ArrayList) this.w).isEmpty()) {
            FrescoHelper.bindDrawableResource(circleImageView, R.color.__res_0x7f06008e);
            return;
        }
        User user = (User) CollectionsKt___CollectionsKt.getOrNull(this.w, this.o);
        if (user == null) {
            FrescoHelper.bindDrawableResource(circleImageView, R.color.__res_0x7f06008e);
            return;
        }
        this.o = (this.o + 1) % ((ArrayList) this.w).size();
        if (user.getAvatarThumb() != null) {
            FrescoHelper.LJFF(circleImageView, user.getAvatarThumb(), circleImageView.getLayoutParams().width, circleImageView.getLayoutParams().height, null, new ControllerListener<ImageInfo>() { // from class: X.0h3p
                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onIntermediateImageFailed(String str, Throwable th) {
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onRelease(String str) {
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onSubmit(String str, Object obj) {
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final /* bridge */ /* synthetic */ void onIntermediateImageSet(String str, ImageInfo imageInfo) {
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                    SearchInterestFilterViewHolder searchInterestFilterViewHolder = this.LIZ;
                    CircleImageView circleImageView2 = circleImageView;
                    searchInterestFilterViewHolder.getClass();
                    FrescoHelper.bindDrawableResource(circleImageView2, R.color.__res_0x7f06008e);
                }

                @Override // com.facebook.drawee.controller.ControllerListener
                public final /* bridge */ /* synthetic */ void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                }
            }, "SearchInterestFilterViewHolder");
        } else {
            FrescoHelper.bindDrawableResource(circleImageView, R.color.__res_0x7f06008e);
        }
        circleImageView.setZ(this.u);
        this.u += 0.01f;
    }

    public final void w2(FeedModel feedModel) {
        CopyOnWriteArrayList<BusinessDataItem> businessData;
        Object objOpt;
        User user;
        JSONObject jSONObject;
        SearchDynamicPatch searchDynamicPatch;
        JSONObject rawDataJson;
        if (SettingsManager.getInstance().getIntValue("dynamically_display_user_avatar_settings", 1) == 1 && feedModel != null && (businessData = feedModel.getBusinessData()) != null) {
            Iterator<BusinessDataItem> it = businessData.iterator();
            while (it.hasNext()) {
                BusinessDataItem next = it.next();
                Integer type = next.getType();
                if (type != null && type.intValue() == 999) {
                    Object data = next.getData();
                    Object objOpt2 = null;
                    if ((data instanceof DynamicCardData) && (searchDynamicPatch = (SearchDynamicPatch) data) != null && (rawDataJson = searchDynamicPatch.getRawDataJson()) != null) {
                        objOpt = rawDataJson.opt("comment_info");
                    } else {
                        objOpt = null;
                    }
                    if ((objOpt instanceof JSONObject) && (jSONObject = (JSONObject) objOpt) != null) {
                        objOpt2 = jSONObject.opt("comment_data");
                    }
                    Comment comment = (Comment) GsonUtil.fromJson(String.valueOf(objOpt2), Comment.class);
                    if (comment != null && (user = comment.getUser()) != null && !user.isBlock() && !user.isBlocked() && this.x.add(user.getUid())) {
                        ((ArrayList) this.w).add(user);
                    }
                }
            }
        }
    }

    public final void t2(C1193700h3l c1193700h3l, C435201fv c435201fv) {
        String strYk1;
        if (c435201fv == null) {
            return;
        }
        c1193700h3l.LIZJ.setText(c435201fv.LIZIZ());
        SearchInterestChannelViewModel searchInterestChannelViewModel = this.A;
        if (searchInterestChannelViewModel != null) {
            strYk1 = searchInterestChannelViewModel.Yk1();
        } else {
            strYk1 = null;
        }
        if (Intrinsics.areEqual(strYk1, c435201fv.LIZ())) {
            c1193700h3l.LIZIZ.setSelected(true);
        } else {
            c1193700h3l.LIZIZ.setSelected(false);
        }
        if (this.B) {
            if (c1193700h3l.LIZIZ.isSelected()) {
                TextViewCompat.setTextAppearance(c1193700h3l.LIZJ, R.style.__res_0x7f120a98);
                c1193700h3l.LIZLLL.setImageResource(R.drawable.__res_0x7f08561a);
                c1193700h3l.LIZLLL.setVisibility(0);
                return;
            } else {
                TextViewCompat.setTextAppearance(c1193700h3l.LIZJ, R.style.__res_0x7f120a9a);
                c1193700h3l.LIZLLL.setVisibility(4);
                return;
            }
        }
        if (c1193700h3l.LIZIZ.isSelected()) {
            TextViewCompat.setTextAppearance(c1193700h3l.LIZJ, R.style.__res_0x7f120a99);
            c1193700h3l.LIZLLL.setImageResource(R.drawable.__res_0x7f08561b);
            c1193700h3l.LIZLLL.setVisibility(0);
        } else {
            TextViewCompat.setTextAppearance(c1193700h3l.LIZJ, R.style.__res_0x7f120a9b);
            c1193700h3l.LIZLLL.setVisibility(4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v46, types: [X.0h3n] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public SearchInterestFilterViewHolder(View itemView, CachalotContext cachalotContext) throws NoSuchMethodException, SecurityException {
        SearchInterestChannelViewModel searchInterestChannelViewModel;
        FragmentActivity fragmentActivity;
        Fragment fragment;
        C874120YAt c874120YAt;
        Object next;
        float f;
        float f2;
        float f3;
        float f4;
        Fragment fragment2;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pic);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_5_res_0x7f0ab7e5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mp5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        C1193700h3l c1193700h3l = new C1193700h3l("general", (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        this.h = c1193700h3l;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pib);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_4_res_0x7f0ab7e4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mp4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        C1193700h3l c1193700h3l2 = new C1193700h3l("discuss", (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
        this.i = c1193700h3l2;
        this.j = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pc8);
        ArrayList arrayList = new ArrayList();
        this.k = arrayList;
        this.l = new ArrayList();
        this.f9402m = new LinkedHashMap();
        this.p = -1;
        int i = 1;
        this.s = true;
        this.w = new ArrayList();
        this.x = new LinkedHashSet();
        C0ZHL c0zhl = (C0ZHL) cachalotContext.LIZLLL(C0ZHL.class);
        this.z = c0zhl;
        if (c0zhl != null && (fragment2 = c0zhl.LIZIZ) != null) {
            searchInterestChannelViewModel = (SearchInterestChannelViewModel) ViewModelProviders.of(fragment2, new C1071180ds9(c0zhl)).get(SearchInterestChannelViewModel.class);
        } else {
            searchInterestChannelViewModel = null;
        }
        this.A = searchInterestChannelViewModel;
        if (c0zhl != null) {
            fragmentActivity = c0zhl.LIZJ;
        } else {
            fragmentActivity = null;
        }
        this.C = C0YQD.LIZ(fragmentActivity);
        this.F = new ALambdaS857S0100000_26(this, 107);
        this.G = new ALambdaS963S0100000_26(this, 6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS40S0100000_2(this, 1851));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1193700h3l.LIZIZ, new ACListenerS39S0200000_26(this, c1193700h3l, 4));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1193700h3l2.LIZIZ, new ACListenerS39S0200000_26(this, c1193700h3l2, 4));
        getContext().getResources();
        getContext().getPackageName();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3zp_res_0x7f0ac26a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3zq_res_0x7f0ac26b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3zr_res_0x7f0ac26c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3zs_res_0x7f0ac26d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3zt_res_0x7f0ac26e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11);
        Iterator it = arrayList.iterator();
        final int i2 = 0;
        while (it.hasNext()) {
            Object next2 = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final CircleImageView circleImageView = (CircleImageView) next2;
            ArrayList arrayList2 = new ArrayList();
            int size = ((ArrayList) this.k).size();
            int i4 = 0;
            while (i4 < size) {
                final ArrayList arrayList3 = new ArrayList();
                float fU2 = u2(circleImageView, i2, i4);
                float fU22 = u2(circleImageView, i2, i4) - (circleImageView.getLayoutParams().width - C850710XIs.LIZIZ(2));
                if (i4 == i3 % ((ArrayList) this.k).size()) {
                    f = 0.1f;
                } else {
                    f = 1.0f;
                }
                if (i4 == i2) {
                    f2 = 0.1f;
                } else {
                    f2 = 1.0f;
                }
                if (i4 == i3 % ((ArrayList) this.k).size()) {
                    f3 = 0.1f;
                } else {
                    f3 = 1.0f;
                }
                float f5 = i4 != i2 ? 1.0f : 0.1f;
                if (i4 == i3 % ((ArrayList) this.k).size()) {
                    f4 = 0.0f;
                } else {
                    f4 = 1.0f;
                }
                float f6 = i;
                float f7 = (fU22 - fU2) / f6;
                float f8 = (f2 - f) / f6;
                float f9 = (f5 - f3) / f6;
                float f10 = ((i4 != i2 ? 1.0f : 0.0f) - f4) / f6;
                float f11 = 0;
                ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(circleImageView, PropertyValuesHolder.ofFloat("translationX", (f7 * f11) + fU2, fU2 + (f7 * f6)), PropertyValuesHolder.ofFloat("alpha", (f11 * f10) + f4, f4 + (f10 * f6)), PropertyValuesHolder.ofFloat("scaleX", f + (f8 * f11), f + (f8 * f6)), PropertyValuesHolder.ofFloat("scaleY", (f9 * f11) + f3, f3 + (f9 * f6)));
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
                objectAnimatorOfPropertyValuesHolder.setDuration(1000L);
                try {
                    Method declaredMethod = ValueAnimator.class.getDeclaredMethod("overrideDurationScale", Float.TYPE);
                    declaredMethod.setAccessible(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, objectAnimatorOfPropertyValuesHolder, new Object[]{Float.valueOf(1.0f)});
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.int27.vie.sea285", "ovani3dusca1", "java/lang/Exception", ProfileManager.VERSION);
                }
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfPropertyValuesHolder, new AnimatorListenerAdapter() { // from class: X.0h3m
                    public DelegateAnimatorListener _d_p;
                    public final /* synthetic */ int a = 0;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        int i5 = this.a;
                        if (i5 == 0) {
                            int i6 = i2;
                            SearchInterestFilterViewHolder searchInterestFilterViewHolder = this;
                            if (i6 == searchInterestFilterViewHolder.p) {
                                searchInterestFilterViewHolder.s2(circleImageView);
                            }
                            SearchInterestFilterViewHolder searchInterestFilterViewHolder2 = this;
                            int i7 = searchInterestFilterViewHolder2.r - 1;
                            searchInterestFilterViewHolder2.r = i7;
                            if (i7 == 0) {
                                searchInterestFilterViewHolder2.n = (searchInterestFilterViewHolder2.n + 1) % ((ArrayList) searchInterestFilterViewHolder2.k).size();
                                SearchInterestFilterViewHolder searchInterestFilterViewHolder3 = this;
                                if (searchInterestFilterViewHolder3.n == 0) {
                                    Iterator it2 = ((ArrayList) searchInterestFilterViewHolder3.k).iterator();
                                    int i8 = 0;
                                    while (it2.hasNext()) {
                                        Object next3 = it2.next();
                                        int i9 = i8 + 1;
                                        if (i8 < 0) {
                                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                                        }
                                        View view = (View) next3;
                                        if (i8 == ((ArrayList) searchInterestFilterViewHolder3.k).size() - 1) {
                                            view.setAlpha(0.0f);
                                            view.setScaleX(0.1f);
                                            view.setScaleY(0.1f);
                                        } else {
                                            view.setAlpha(1.0f);
                                            view.setScaleX(1.0f);
                                            view.setScaleY(1.0f);
                                        }
                                        view.setTranslationX(0.0f);
                                        i8 = i9;
                                    }
                                }
                                SearchInterestFilterViewHolder searchInterestFilterViewHolder4 = this;
                                if (searchInterestFilterViewHolder4.f9403t && searchInterestFilterViewHolder4.j.isShown()) {
                                    SearchInterestFilterViewHolder searchInterestFilterViewHolder5 = this;
                                    if (searchInterestFilterViewHolder5.f9403t && searchInterestFilterViewHolder5.r == 0) {
                                        ThreadUtils.LIZJ(1000L, searchInterestFilterViewHolder5.H);
                                    }
                                }
                            }
                            this.f9402m.put(Integer.valueOf(i2), 0);
                            return;
                        }
                        arrayList3.get(i5 + 1).start();
                        this.f9402m.put(Integer.valueOf(i2), Integer.valueOf(this.a + 1));
                    }
                });
                arrayList3.add(objectAnimatorOfPropertyValuesHolder);
                arrayList2.add(arrayList3);
                i4++;
                i = 1;
            }
            ((ArrayList) this.l).add(arrayList2);
            i2 = i3;
        }
        SearchInterestChannelViewModel searchInterestChannelViewModel2 = this.A;
        if (searchInterestChannelViewModel2 != null) {
            Function0<Unit> callback = this.F;
            Intrinsics.checkNotNullParameter(callback, "callback");
            searchInterestChannelViewModel2.i.add(callback);
        }
        SearchInterestChannelViewModel searchInterestChannelViewModel3 = this.A;
        if (searchInterestChannelViewModel3 != null) {
            Function2<Boolean, FeedModel, Unit> callback2 = this.G;
            Intrinsics.checkNotNullParameter(callback2, "callback");
            searchInterestChannelViewModel3.j.add(callback2);
        }
        C0ZHL c0zhl2 = this.z;
        if (c0zhl2 != null && (fragment = c0zhl2.LIZIZ) != null && (c874120YAt = c0zhl2.LIZLLL) != null) {
            Iterator<T> it2 = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (next == null || (next instanceof AbstractC1184630gp8)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AbstractC1184630gp8 abstractC1184630gp8 = (AbstractC1184630gp8) (next instanceof AbstractC1184630gp8 ? next : null);
            if (abstractC1184630gp8 != null) {
                abstractC1184630gp8.LJJIIZI(fragment, new AObjectS164S0100000_26(this, 12));
                abstractC1184630gp8.LJJJJJ(fragment, new AObjectS164S0100000_26(this, 13));
            }
        }
        itemView.setBackgroundColor(0);
        this.H = new Runnable() { // from class: X.0h3n
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SearchInterestFilterViewHolder searchInterestFilterViewHolder = this.a;
                int i5 = searchInterestFilterViewHolder.r;
                if (i5 == 0 && searchInterestFilterViewHolder.f9403t) {
                    searchInterestFilterViewHolder.r = i5 + ((ArrayList) searchInterestFilterViewHolder.k).size();
                    SearchInterestFilterViewHolder searchInterestFilterViewHolder2 = this.a;
                    int i6 = searchInterestFilterViewHolder2.q;
                    searchInterestFilterViewHolder2.p = i6;
                    searchInterestFilterViewHolder2.q = (i6 + 1) % ((ArrayList) searchInterestFilterViewHolder2.k).size();
                    SearchInterestFilterViewHolder searchInterestFilterViewHolder3 = this.a;
                    int i7 = 0;
                    for (List<List<Animator>> list : searchInterestFilterViewHolder3.l) {
                        int i8 = i7 + 1;
                        if (i7 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        list.get(searchInterestFilterViewHolder3.n).get(0).start();
                        i7 = i8;
                    }
                }
            }
        };
    }

    public final float u2(CircleImageView circleImageView, int i, int i2) {
        float fLIZIZ = circleImageView.getLayoutParams().width - C850710XIs.LIZIZ(2);
        if (i2 > i) {
            return fLIZIZ * (this.k.size() - i2);
        }
        return fLIZIZ * (-i2);
    }
}

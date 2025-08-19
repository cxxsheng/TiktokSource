package com.ss.android.ugc.aweme.shortvideo.ui;

import X.AnonymousClass1165;
import X.C0XNL;
import X.C1389610m9k;
import X.C2252381Cz3;
import X.C2268221DjV;
import X.C427150GiE;
import X.C706770RhA;
import X.C748050TFw;
import X.C758090Thk;
import X.C758120Thn;
import X.C765500Tth;
import X.RunnableC758100Thl;
import Y.AObjectS309S0100000_18;
import Y.ARunnableS354S0100000_18;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.geofencing.PublishSettingItem;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.exp.PrivacyUserSelectListOptDowngrade;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.privacy.service.permission.PermissionAwemeType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.ui.PermissionSettingItem;
import com.ss.android.ugc.aweme.shortvideo.util.PublishPermissionUtilsKt;
import com.ss.android.ugc.aweme.spi.PermissionUsageSceneDataImpl;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public class PermissionSettingItem extends PublishSettingItem implements View.OnClickListener {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f12571t = 0;
    public ArrayList<View.OnClickListener> j;
    public int k;
    public List<User> l;

    /* renamed from: m, reason: collision with root package name */
    public List<User> f12572m;
    public List<String> n;
    public int o;
    public String p;
    public final RunnableC758100Thl q;
    public boolean r;
    public boolean s;

    public int getAllowRecommend() {
        return this.o;
    }

    public List<String> getDontShareUidList() {
        return this.n;
    }

    public List<User> getExcludeUserList() {
        return this.l;
    }

    public List<User> getPartSeeUserList() {
        return this.f12572m;
    }

    public int getPermission() {
        return this.k;
    }

    public String getPreventSelfSeeReason() {
        return this.p;
    }

    public final boolean LIZJ() {
        if (this.r || this.s || C748050TFw.LJIILJJIL() >= 3) {
            return false;
        }
        return true;
    }

    public static Boolean LJII() {
        if (C2268221DjV.LIZ().getAccountService().getCurrentUser() != null) {
            return Boolean.valueOf(C2268221DjV.LIZ().getAccountService().getCurrentUser().isSecret());
        }
        return Boolean.FALSE;
    }

    private Boolean getGlobalHideSearch() {
        if (C2268221DjV.LIZ().getAccountService().getCurrentUser() != null) {
            return Boolean.valueOf(C2268221DjV.LIZ().getAccountService().getCurrentUser().LIZLLL());
        }
        return Boolean.FALSE;
    }

    public final boolean LIZIZ() {
        boolean zHasCloseFriends = PrivacyPermissionService.LIZIZ.hasCloseFriends();
        if (this.r || LJII().booleanValue() || zHasCloseFriends) {
            return false;
        }
        return !Keva.getRepo("publish_exclude").getBoolean("exclude_guide_showed", false);
    }

    public final void LJIIIIZZ() {
        if (this.c != null && C2268221DjV.LIZ().LJJLIIIJLJLI().fontScale() > 1.0f) {
            this.c.setEllipsize(TextUtils.TruncateAt.END);
            int i = this.i.getLayoutParams().width;
            int i2 = ((LinearLayout.LayoutParams) this.i.getLayoutParams()).leftMargin;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.c.getLayoutParams();
            layoutParams.width = (int) (((C706770RhA.LJIIIZ(getContext()) - i) + i2) - C427150GiE.LIZ(33.0d));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, layoutParams);
        }
    }

    public final void LJIILIIL() {
        if (LIZJ()) {
            this.b.setVisibility(0);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.b.getLayoutParams();
            layoutParams.bottomMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, layoutParams);
            C748050TFw c748050TFw = C748050TFw.LIZ;
            String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
            Keva keva = C748050TFw.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PUBLISH_PERMISSION_DOT-");
            sb.append(currentUserID);
            keva.storeInt(StringBuilderCache.release(sb), C748050TFw.LJIILJJIL() + 1);
            this.s = true;
        }
    }

    public void setAllowRecommend(int i) {
        this.o = i;
    }

    public void setFromChangePrivacy(boolean z) {
        this.r = z;
    }

    public final String LJI(int i) {
        return getContext().getString(i);
    }

    public static List LJFF(List list) {
        if (CollectionUtils.isEmpty(list)) {
            return new ArrayList();
        }
        return new ArrayList(list);
    }

    public final void LIZ(View.OnClickListener onClickListener) {
        if (this.j == null) {
            this.j = new ArrayList<>();
        }
        this.j.add(onClickListener);
    }

    public final void LJIIJJI(int i) {
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.LJIIJ()) {
            setDrawableLeft(privacyPermissionService.LIZIZ(R.drawable.__res_0x7f082fc8, R.color.__res_0x7f060180, getContext()));
        } else {
            setDrawableLeft(i);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJ(this, view);
        } else {
            OperateMonitor.onClick(view, getClass().getName());
            LJ(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.geofencing.PublishSettingItem, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.PermissionSettingItem", "com_ss_android_ugc_aweme_shortvideo_ui_PermissionSettingItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIL(Boolean bool) {
        if (LIZIZ()) {
            this.b.setVisibility(0);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.b.getLayoutParams();
            layoutParams.bottomMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, layoutParams);
            if (!bool.booleanValue()) {
                setSubtitle(C765500Tth.LIZIZ().getString(R.string.__res_0x7f117246));
            }
            TimonTransmit.android_view_View_postDelayed(this.f, new Runnable() { // from class: X.0Thm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PermissionSettingItem permissionSettingItem = this.a;
                    TimonTransmit.android_view_View_postDelayed(permissionSettingItem.f, new ARunnableS354S0100000_18(permissionSettingItem, 2), 500L);
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(permissionSettingItem.f, "alpha", 1.0f, 0.0f, 1.0f);
                    objectAnimatorOfFloat.setDuration(1000L);
                    objectAnimatorOfFloat.start();
                }
            }, 3500L);
            Keva.getRepo("publish_exclude").storeBoolean("exclude_guide_showed", true);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Thl] */
    public PermissionSettingItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k = -1;
        this.n = new ArrayList();
        this.o = 0;
        this.q = new Runnable() { // from class: X.0Thl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PermissionSettingItem permissionSettingItem = this.a;
                TimonTransmit.android_view_View_postDelayed(permissionSettingItem.f, new ARunnableS354S0100000_18(permissionSettingItem, 3), 500L);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(permissionSettingItem.f, "alpha", 1.0f, 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(1000L);
                objectAnimatorOfFloat.start();
            }
        };
        this.r = false;
        this.s = false;
        setDrawableLeft(ContextCompat.getDrawable(context, R.drawable.__res_0x7f082a15));
        setTitle(R.string.__res_0x7f116ca2);
        setSubtitle(R.string.__res_0x7f1171a9);
        if (!SettingsManager.getInstance().getBooleanValue("private_available", true)) {
            setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, this);
    }

    public static void LJ(PermissionSettingItem permissionSettingItem, View view) {
        String simpleName;
        permissionSettingItem.getClass();
        if (CreativeLoginDSLKt.LJIIIIZZ()) {
            CreativeLoginDSLKt.LIZ(new AObjectS309S0100000_18(permissionSettingItem, 16));
        } else {
            if (permissionSettingItem.s) {
                C748050TFw c748050TFw = C748050TFw.LIZ;
                String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
                Keva keva = C748050TFw.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PUBLISH_PERMISSION_DOT-");
                sb.append(currentUserID);
                keva.storeInt(StringBuilderCache.release(sb), 3);
            }
            permissionSettingItem.b.setVisibility(8);
            if (!CollectionUtils.isEmpty(permissionSettingItem.j)) {
                Iterator<View.OnClickListener> it = permissionSettingItem.j.iterator();
                while (it.hasNext()) {
                    it.next().onClick(view);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(permissionSettingItem.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.PermissionSettingItem", "com_ss_android_ugc_aweme_shortvideo_ui_PermissionSettingItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJIIJ(int i, int i2, List list) {
        String strLIZJ;
        int size;
        TimonTransmit.android_view_View_removeCallbacks(this.f, this.q);
        if (list != null) {
            strLIZJ = PublishPermissionUtilsKt.LIZJ(list);
        } else {
            strLIZJ = "";
        }
        TextView textView = this.c;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        LIZLLL(i, size, textView, strLIZJ);
        this.k = i;
        if (i == 146 || i == 164) {
            this.n = list;
        }
        this.o = i2;
        if (!PrivacyUserSelectListOptDowngrade.isDowngrade() && list != null) {
            if (CollectionUtils.isEmpty(list)) {
                this.n = new ArrayList();
            } else {
                this.n = new ArrayList(list);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0565  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(int r14, java.util.List<com.ss.android.ugc.aweme.profile.model.User> r15, int r16) {
        /*
            Method dump skipped, instructions count: 1450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.PermissionSettingItem.LJIIIZ(int, java.util.List, int):void");
    }

    public final void LIZLLL(int i, int i2, TextView textView, String str) {
        C758090Thk c758090Thk = (C758090Thk) PermissionUsageSceneDataImpl.LIZLLL().LIZJ(null, new C1389610m9k(i, PermissionAwemeType.STORY, "story_permission_setting_item_resource"), C758090Thk.class);
        if (c758090Thk == null) {
            setSubtitle("");
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextPrimary));
            setDrawableLeft(R.drawable.__res_0x7f082fc8);
            StringBuilder sb = new StringBuilder();
            if (i == 163) {
                String strLIZ = AnonymousClass1165.LIZ("mate");
                if (strLIZ != null && !strLIZ.isEmpty()) {
                    sb.append(strLIZ);
                } else {
                    sb.append(LJI(R.string.__res_0x7f113343));
                }
                setDrawableLeft(PrivacyPermissionService.LIZIZ.LIZIZ(R.drawable.__res_0x7f082fc8, R.color.TextPrimary, getContext()));
            } else if (i == 2) {
                sb.append("互相关注的人可见");
                setDrawableLeft(PrivacyPermissionService.LIZIZ.LIZIZ(R.drawable.__res_0x7f082fc8, R.color.TextPrimary, getContext()));
            } else if (i != 164 && i != 146) {
                PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                if (privacyPermissionService.LJIIZILJ(Integer.valueOf(i))) {
                    sb.append(LJI(R.string.__res_0x7f1114b7));
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0600fd));
                    setDrawableLeft(privacyPermissionService.LIZIZ(R.drawable.__res_0x7f082fa3, R.color.__res_0x7f060180, getContext()));
                } else if (i == 1) {
                    sb.append(LJI(R.string.__res_0x7f1184a0));
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0600fd));
                    setDrawableLeft(R.drawable.__res_0x7f082a18);
                }
            } else {
                String strLIZ2 = AnonymousClass1165.LIZ("dont_share");
                if (TextUtils.isEmpty(strLIZ2)) {
                    sb.append(LJI(R.string.__res_0x7f11720a));
                } else {
                    sb.append(strLIZ2);
                }
                if (!TextUtils.isEmpty(str)) {
                    sb.append(" · ");
                    sb.append(str);
                }
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0600fd));
                setDrawableLeft(PrivacyPermissionService.LIZIZ.LIZIZ(R.drawable.__res_0x7f082fc8, R.color.__res_0x7f060180, getContext()));
            }
            setTitle(sb.toString());
            LJIIIIZZ();
            setContentDescription(((Object) sb) + getContext().getString(R.string.__res_0x7f1166ce));
            return;
        }
        setSubtitle("");
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextPrimary));
        PrivacyPermissionService privacyPermissionService2 = PrivacyPermissionService.LIZIZ;
        setDrawableLeft(privacyPermissionService2.LIZIZ(C758120Thn.LIZ(c758090Thk), R.color.TextPrimary, getContext()));
        StringBuilder sb2 = new StringBuilder();
        String strLIZJ = c758090Thk.LIZJ();
        String strLJ = c758090Thk.LJ();
        String strLIZIZ = c758090Thk.LIZIZ();
        if (strLIZIZ != null && !strLIZIZ.isEmpty() && C2252381Cz3.LIZIZ.LIZIZ().LJIIJ()) {
            sb2.append(strLIZIZ);
        } else if (AccountProxyService.userService().getCurUser().isSecret() && !TextUtils.isEmpty(strLIZJ)) {
            sb2.append(c758090Thk.LIZJ());
        } else if (!TextUtils.isEmpty(strLJ) && i2 > 0) {
            sb2.append(String.format(strLJ, Integer.valueOf(i2)));
        } else {
            sb2.append(c758090Thk.LIZLLL());
        }
        if (i != 164 && i != 146 && !privacyPermissionService2.LJIIZILJ(Integer.valueOf(i))) {
            if (i == 1) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0600fd));
                setDrawableLeft(privacyPermissionService2.LIZIZ(C758120Thn.LIZ(c758090Thk), R.color.__res_0x7f0600fd, getContext()));
            }
        } else {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0600fd));
            setDrawableLeft(privacyPermissionService2.LIZIZ(C758120Thn.LIZ(c758090Thk), R.color.__res_0x7f060180, getContext()));
        }
        setTitle(sb2.toString());
        LJIIIIZZ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append((Object) sb2);
        sb3.append(getContext().getString(R.string.__res_0x7f1166ce));
        setContentDescription(StringBuilderCache.release(sb3));
    }
}

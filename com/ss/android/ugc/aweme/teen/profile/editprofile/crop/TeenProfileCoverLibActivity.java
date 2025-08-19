package com.ss.android.ugc.aweme.teen.profile.editprofile.crop;

import X.ActivityC1298470jmk;
import X.C0L5O;
import X.C1032730cs8;
import X.C1221010hlo;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1305620jyH;
import X.C819590Vyk;
import X.InterfaceC1277604sV;
import X.InterfaceC817150Vuo;
import Y.AComparatorS796S0100000_12;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.gson.Gson;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import com.ss.android.ugc.aweme.teen.profile.editprofile.crop.TeenProfileCoverLibActivity;
import com.ss.android.ugc.aweme.teen.profile.editprofile.utils.UrlModelWrap;
import com.ss.android.ugc.aweme.teen.profile.presenter.TeenUserPresenter;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS425S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class TeenProfileCoverLibActivity extends ActivityC1298470jmk implements C0L5O, WeakHandler.IHandler {
    public TextTitleBar a;
    public RecyclerView b;
    public DmtStatusView c;
    public TeenUserPresenter d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;

    @Override // X.C0L5O
    public final void onAllUpdateFinish(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.ActivityC1298470jmk, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        if (!TiktokSkinHelper.isNightMode()) {
            immersionBarWith.statusBarDarkFont(true);
        }
        immersionBarWith.init();
    }

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.pr.edi2.cro2.TeenProfileCoverLibActivity", "com_ss_android_ugc_aweme_teen_profile_editprofile_crop_TeenProfileCoverLibActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.te.pr.edi2.cro2.TeenProfileCoverLibActivity", "com_ss_android_ugc_aweme_teen_profile_editprofile_crop_TeenProfileCoverLibActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Object obj = msg.obj;
        if (obj instanceof Exception) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Exception");
            C819590Vyk.LJFF(this, (Throwable) obj, R.string.__res_0x7f11891f);
        } else {
            if (!(obj instanceof TeenUserSelf)) {
                return;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf");
            C1305620jyH.LIZIZ.updateCurrentUser((TeenUserSelf) obj);
            finish();
        }
    }

    @Override // X.ActivityC1298470jmk, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        Object objFromJson;
        String name = TeenProfileCoverLibActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d36a0);
        this.a = (TextTitleBar) findViewById(R.id.title_bar);
        this.b = (RecyclerView) findViewById(R.id.wm5);
        this.c = (DmtStatusView) findViewById(R.id.uje);
        this.e = (int) UIUtils.dip2Px(this, 16.0f);
        this.f = (int) UIUtils.dip2Px(this, 16.0f);
        this.g = (int) UIUtils.dip2Px(this, 16.0f);
        this.h = (int) UIUtils.dip2Px(this, 8.0f);
        this.i = (int) UIUtils.dip2Px(this, 8.0f);
        TextTitleBar textTitleBar = this.a;
        if (textTitleBar != null) {
            textTitleBar.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0L1c
                @Override // X.InterfaceC817150Vuo
                public final void onEndBtnClick(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                }

                @Override // X.InterfaceC817150Vuo
                public final void onBackClick(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    this.a.onBackPressed();
                }
            });
        }
        C1032730cs8 c1032730cs8 = new C1032730cs8();
        C1221010hlo c1221010hlo = new C1221010hlo(this, "profile");
        if (TiktokSkinHelper.isNightMode()) {
            str = "default_profile_cover_url";
        } else {
            str = "default_profile_cover_url_white";
        }
        Set<String> stringSet = c1221010hlo.LIZ.getStringSet(str, new HashSet());
        ArrayList arrayList = new ArrayList();
        for (String str2 : stringSet) {
            UrlModelWrap.Companion.getClass();
            if (TextUtils.isEmpty(str2)) {
                objFromJson = null;
            } else {
                objFromJson = GsonProtectorUtils.fromJson(new Gson(), str2, (Class<Object>) UrlModelWrap.class);
            }
            arrayList.add(objFromJson);
        }
        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS796S0100000_12(AFLambdaS425S0000000_12.get$arr$(32), 3));
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            UrlModelWrap urlModelWrap = (UrlModelWrap) it.next();
            if (urlModelWrap != null) {
                arrayList2.add(urlModelWrap.getUrlModel());
            }
        }
        c1032730cs8.setData(arrayList2);
        c1032730cs8.x = new InterfaceC1277604sV() { // from class: X.0L1b
            @Override // X.InterfaceC1277604sV
            public final void LIZ(UrlModel urlModel) {
                String uri;
                TeenProfileCoverLibActivity teenProfileCoverLibActivity = this.LIZ;
                teenProfileCoverLibActivity.getClass();
                String uri2 = null;
                if (urlModel != null) {
                    uri = urlModel.getUri();
                } else {
                    uri = null;
                }
                if (!TextUtils.isEmpty(uri)) {
                    DmtStatusView dmtStatusView = teenProfileCoverLibActivity.c;
                    if (dmtStatusView != null) {
                        dmtStatusView.showLoading();
                    }
                    HashMap map = new HashMap();
                    if (urlModel != null) {
                        uri2 = urlModel.getUri();
                    }
                    map.put("cover_uri", uri2);
                    map.put("cover_source", "3");
                    TeenUserPresenter teenUserPresenter = teenProfileCoverLibActivity.d;
                    if (teenUserPresenter != null) {
                        teenUserPresenter.LIZ(10, map);
                    }
                }
            }
        };
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new WrapLinearLayoutManager(this, 1));
        }
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            final int i = this.e;
            final int i2 = this.f;
            final int i3 = this.g;
            final int i4 = this.h;
            final int i5 = this.i;
            recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration(i, i2, i3, i4, i5) { // from class: X.05TB
                public final int a;
                public final int b;
                public final int c;
                public final int d;
                public final int e;

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    if (childAdapterPosition == 0) {
                        outRect.set(this.a, this.b, this.c, this.e / 2);
                        return;
                    }
                    Intrinsics.checkNotNull(parent.getAdapter());
                    if (childAdapterPosition == r0.getItemCount() - 1) {
                        outRect.set(this.a, this.e / 2, this.c, this.d);
                        return;
                    }
                    int i6 = this.a;
                    int i7 = this.e;
                    outRect.set(i6, i7 / 2, this.c, i7 / 2);
                }

                {
                    this.a = i;
                    this.b = i2;
                    this.c = i3;
                    this.d = i4;
                    this.e = i5;
                }
            });
        }
        RecyclerView recyclerView3 = this.b;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(c1032730cs8);
        }
        DmtStatusView dmtStatusView = this.c;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(this));
        }
        TeenUserPresenter teenUserPresenter = new TeenUserPresenter(0);
        this.d = teenUserPresenter;
        teenUserPresenter.LIZ = this;
    }

    @Override // X.C0L5O
    public final void onUserUpdateFailed(Exception exc, int i) {
        if (isViewValid() && this.d != null) {
            DmtStatusView dmtStatusView = this.c;
            if (dmtStatusView != null) {
                dmtStatusView.setVisibility(8);
            }
            C819590Vyk.LJFF(this, exc, R.string.__res_0x7f11891f);
        }
    }

    @Override // X.C0L5O
    public final void onHitIllegalMsg(String str, boolean z) {
        if (!isViewValid()) {
            return;
        }
        DmtStatusView dmtStatusView = this.c;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        DmtToast.makeNeutralToast(getApplicationContext(), str).show();
        if (z) {
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TeenProfileCoverLibActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // X.C0L5O
    public final void onUserUpdateSuccess(User data, int i, String str) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!isViewValid()) {
            return;
        }
        if (!StringUtilsKt.isNonNullOrEmpty(str)) {
            str = getString(R.string.__res_0x7f1189d8);
        }
        DmtToast.makeNeutralToast(getApplicationContext(), str).show();
        DmtStatusView dmtStatusView = this.c;
        if (dmtStatusView != null) {
            dmtStatusView.setVisibility(8);
        }
        C1305620jyH.LIZIZ.queryUser(null, null);
        finish();
    }
}

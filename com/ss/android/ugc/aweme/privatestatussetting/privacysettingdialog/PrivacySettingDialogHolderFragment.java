package com.ss.android.ugc.aweme.privatestatussetting.privacysettingdialog;

import X.C21629519e6;
import X.C2255381D9h;
import X.C2255421D9l;
import X.C2255441D9n;
import X.C2255451D9o;
import X.C2255461D9p;
import X.C2255511D9u;
import X.C2255641DAh;
import X.C2272281Dq3;
import X.C530450KkS;
import X.C5669022u;
import X.InterfaceC748680TIh;
import Y.ADListenerS727S0100000_48;
import Y.AObjectS183S0100000_48;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStarAtlas;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.privacy.model.PrivacyConstants;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelScene;
import com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionService;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.privacy.service.permission.PermissionAwemeType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.services.scheduledpublish.ScheduledPublishShowLocationExperiment;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.spi.PermissionUsageSceneDataImpl;
import com.ss.android.ugc.aweme.spi.PrivacyPermissionServiceImpl;
import com.ss.ugc.aweme.AdmireAuth;
import com.ss.ugc.aweme.CommentPermissionInfo;
import com.ss.ugc.aweme.XiGuaBaseInfo;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class PrivacySettingDialogHolderFragment extends AbsFragment {
    public static final /* synthetic */ int u = 0;
    public boolean g;
    public C2255381D9h h;
    public BaseListFragmentPanel j;
    public Aweme k;
    public C5669022u l;

    /* renamed from: m, reason: collision with root package name */
    public LifecycleOwner f11781m;
    public List<? extends User> n;
    public List<? extends User> o;
    public List<? extends User> p;
    public List<String> q;
    public boolean r;
    public boolean s;
    public int c = -1;
    public int d = -1;
    public int e = 3;
    public String f = "";

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11782t = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 622));

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/privatestatussetting/privacysettingdialog/PrivacySettingDialogHolderFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PrivacySettingDialogHolderFragment";
    }

    public final int getMEnterFrom() {
        return ((Number) this.f11782t.getValue()).intValue();
    }

    public final boolean getHasScheduledPublish() {
        Aweme aweme = this.k;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme = null;
        }
        VideoControl videoControl = aweme.getVideoControl();
        if (videoControl != null && videoControl.timerStatus == 0 && ScheduledPublishShowLocationExperiment.INSTANCE.enableShow()) {
            return true;
        }
        return false;
    }

    public final void removeFragment() {
        Fragment fragmentFindFragmentByTag;
        FragmentManager fragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        try {
            FragmentManager fragmentManager2 = getFragmentManager();
            if (fragmentManager2 != null && (fragmentFindFragmentByTag = fragmentManager2.findFragmentByTag("PrivacySettingDialogHolder")) != null && (fragmentManager = getFragmentManager()) != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
                fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pri11.pri12.pri13", "remfr", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th);
        }
    }

    public final String vV() {
        List<String> list = this.q;
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            List<String> list2 = this.q;
            if (list2 != null) {
                int size = list2.size();
                for (int i = 0; i < size; i++) {
                    sb.append(list2.get(i));
                    if (i != list2.size() - 1) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
            }
            return sb.toString();
        }
        return "";
    }

    public final boolean isShowAdvanceSettingsForConsumer() {
        Boolean boolValueOf;
        boolean z;
        boolean z2;
        C530450KkS.LIZIZ.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImagesAdvanceSettings#DetailPage#isShowAdvanceSettings -> ");
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        Aweme aweme = this.k;
        Aweme aweme2 = null;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme = null;
        }
        sb.append(commentServiceLLLL.LJ(aweme));
        sb.append(", ");
        Aweme aweme3 = this.k;
        if (aweme3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme3 = null;
        }
        CommentPermissionInfo commentPermissionInfo = aweme3.commentPermissionInfo;
        if (commentPermissionInfo != null) {
            boolValueOf = Boolean.valueOf(commentPermissionInfo.itemDetailEntry);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        if (getMEnterFrom() != 2 && getMEnterFrom() != 3 && getMEnterFrom() != 4) {
            z = false;
        } else {
            z = true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" mAweme != null ");
        if (this.k == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
        }
        sb2.append(true);
        StringBuilderCache.release(sb2);
        if (this.k == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            if (Unit.INSTANCE == null) {
                return false;
            }
        }
        if (!z) {
            return false;
        }
        Aweme aweme4 = this.k;
        if (aweme4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme4 = null;
        }
        if (aweme4.isMeteor()) {
            return false;
        }
        CommentService commentServiceLLLL2 = CommentServiceImpl.LLLL();
        Aweme aweme5 = this.k;
        if (aweme5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme5 = null;
        }
        if (commentServiceLLLL2.LJ(aweme5)) {
            Aweme aweme6 = this.k;
            if (aweme6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme6 = null;
            }
            CommentPermissionInfo commentPermissionInfo2 = aweme6.commentPermissionInfo;
            if (commentPermissionInfo2 != null && commentPermissionInfo2.itemDetailEntry) {
                return true;
            }
        }
        Aweme aweme7 = this.k;
        if (aweme7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme7 = null;
        }
        AdmireAuth admireAuth = aweme7.admireAuth;
        if (admireAuth != null && admireAuth.isShowAdmireButton == 1) {
            Aweme aweme8 = this.k;
            if (aweme8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme8 = null;
            }
            if (!aweme8.isStory()) {
                PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                Aweme aweme9 = this.k;
                if (aweme9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                    aweme9 = null;
                }
                if (!privacyPermissionService.LIZ(aweme9)) {
                    return true;
                }
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(" mAweme?.awemeType != CommonModelConstants.IAwemeType.LIVE_PLAYBACK");
        Aweme aweme10 = this.k;
        if (aweme10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme10 = null;
        }
        if (aweme10.getAwemeType() == 59) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb3.append(!z2);
        StringBuilderCache.release(sb3);
        Aweme aweme11 = this.k;
        if (aweme11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
        } else {
            aweme2 = aweme11;
        }
        if (aweme2.getAwemeType() == 59) {
            return false;
        }
        return true;
    }

    public final void showDialog() {
        int excludeStatus;
        boolean z;
        boolean z2;
        List userList;
        if (this.k == null) {
            removeFragment();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n            展示权限弹窗mPermission：");
        sb.append(this.c);
        sb.append("\n            ");
        CrashlyticsWrapper.log("PrivacyPermissionLog", StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
        Aweme aweme = this.k;
        Aweme aweme2 = null;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme = null;
        }
        AwemeStatus status = aweme.getStatus();
        if (status != null) {
            excludeStatus = status.getExcludeStatus();
        } else {
            excludeStatus = -1;
        }
        if (excludeStatus > -1) {
            z = true;
        } else {
            z = false;
        }
        this.h = null;
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.LJJJJZI()) {
            C2255441D9n c2255441D9n = C2255441D9n.a;
            C2255441D9n.b = new WeakReference<>(this);
            C2255461D9p c2255461D9p = new C2255461D9p();
            c2255461D9p.LIZ.LIZ = this;
            Aweme aweme3 = this.k;
            if (aweme3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme3 = null;
            }
            c2255461D9p.LIZ.LIZJ = aweme3;
            Aweme aweme4 = this.k;
            if (aweme4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme4 = null;
            }
            PermissionAwemeType permissionAwemeType = PermissionUsageSceneDataImpl.LIZLLL().LIZ(aweme4);
            if (permissionAwemeType == null) {
                permissionAwemeType = PermissionAwemeType.NORMAL;
            }
            Intrinsics.checkNotNullParameter(permissionAwemeType, "permissionAwemeType");
            C2255451D9o c2255451D9o = c2255461D9p.LIZ;
            c2255451D9o.getClass();
            c2255451D9o.LIZLLL = permissionAwemeType;
            c2255461D9p.LIZ.LJ = this.c;
            PermissionPanelScene scene = PermissionPanelScene.DETAIL;
            Intrinsics.checkNotNullParameter(scene, "scene");
            C2255451D9o c2255451D9o2 = c2255461D9p.LIZ;
            c2255451D9o2.getClass();
            c2255451D9o2.LJFF = scene;
            Boolean boolValueOf = Boolean.valueOf(!IPadCommonServiceDelegate.INSTANCE.LJIIZILJ());
            C2255451D9o c2255451D9o3 = c2255461D9p.LIZ;
            c2255451D9o3.LJIIIIZZ = boolValueOf;
            c2255451D9o3.LJIL = true;
            if (!isShowAdvanceSettingsForConsumer() && getMEnterFrom() != 1 && getMEnterFrom() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            C2255451D9o c2255451D9o4 = c2255461D9p.LIZ;
            c2255451D9o4.LJIIJ = z2;
            c2255451D9o4.LJIILIIL = c2255441D9n;
            List<? extends User> list = this.n;
            if (list == null || (userList = CollectionsKt___CollectionsKt.filterNotNull(list)) == null) {
                userList = CollectionsKt__CollectionsKt.emptyList();
            }
            Intrinsics.checkNotNullParameter(userList, "userList");
            C2255451D9o c2255451D9o5 = c2255461D9p.LIZ;
            List<User> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) userList);
            c2255451D9o5.getClass();
            Intrinsics.checkNotNullParameter(mutableList, "<set-?>");
            c2255451D9o5.LJIILL = mutableList;
            Pair[] pairArr = new Pair[6];
            pairArr[0] = TuplesKt.to("enter_from", this.f);
            pairArr[1] = TuplesKt.to("pageEnterFrom", "video_detail");
            pairArr[2] = TuplesKt.to("isPublish", Boolean.FALSE);
            Aweme aweme5 = this.k;
            if (aweme5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            } else {
                aweme2 = aweme5;
            }
            pairArr[3] = TuplesKt.to("isNewStory", Boolean.valueOf(C21629519e6.LJJJZ(aweme2)));
            pairArr[4] = TuplesKt.to(Scene.SCENE_SERVICE, Integer.valueOf(scene.getValue()));
            pairArr[5] = TuplesKt.to("enter_method", "");
            Map<String, ? extends Object> extraMap = MapsKt__MapsKt.mutableMapOf(pairArr);
            Intrinsics.checkNotNullParameter(extraMap, "extraMap");
            C2255451D9o c2255451D9o6 = c2255461D9p.LIZ;
            c2255451D9o6.getClass();
            c2255451D9o6.LJIJJ = extraMap;
            privacyPermissionService.LJJIJLIJ(c2255461D9p.LIZ);
            return;
        }
        C2255421D9l c2255421D9l = C2255421D9l.a;
        C2255421D9l.b = new WeakReference<>(this);
        IAVPublishService iAVPublishServicePublishService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService();
        FragmentManager childFragmentManager = getChildFragmentManager();
        int i = this.e;
        int i2 = this.c;
        List<? extends User> list2 = this.n;
        Aweme aweme6 = this.k;
        if (aweme6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme6 = null;
        }
        String aid = aweme6.getAid();
        Aweme aweme7 = this.k;
        if (aweme7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme7 = null;
        }
        String str = this.f;
        boolean zLJIIZILJ = IPadCommonServiceDelegate.INSTANCE.LJIIZILJ();
        boolean hasScheduledPublish = getHasScheduledPublish();
        C2272281Dq3 c2272281Dq3 = C2272281Dq3.LIZIZ;
        Aweme aweme8 = this.k;
        if (aweme8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme8 = null;
        }
        InterfaceC748680TIh interfaceC748680TIhShowPublishPermissionDialog = iAVPublishServicePublishService.showPublishPermissionDialog(childFragmentManager, new C2255641DAh(i, i2, 1, list2, null, aid, z, aweme7, str, "video_detail", null, false, false, c2272281Dq3.LIZJ(aweme8), 0, false, null, null, false, null, zLJIIZILJ, hasScheduledPublish, false, false, false, false, null, 262126608), null, c2255421D9l);
        if (interfaceC748680TIhShowPublishPermissionDialog != null) {
            interfaceC748680TIhShowPublishPermissionDialog.setOnDismissListener(new ADListenerS727S0100000_48(this, 9));
        }
    }

    public final void wV(int i) throws JSONException {
        String visiblePermissionDesc = PrivacyPermissionService.LIZIZ.getVisiblePermissionDesc(i, false, "");
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(visiblePermissionDesc)) {
                jSONObject.put("to_status", visiblePermissionDesc);
            }
            Aweme aweme = this.k;
            if (aweme == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme = null;
            }
            if (aweme.getAwemeType() == 2) {
                jSONObject.put("is_photo", 1);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri11.pri12.pri13", "pri4stam", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void onSelectPrivacySettingEvent(int i, String str) {
        String str2;
        String str3 = str;
        if (!TextUtils.equals(str3, "click_confirm") && !TextUtils.equals(str3, "auto")) {
            return;
        }
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        String visiblePermissionDesc = privacyPermissionService.getVisiblePermissionDesc(i, true, "public");
        Aweme aweme = this.k;
        Aweme aweme2 = null;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme = null;
        }
        String strLJJJI = privacyPermissionService.LJJJI(aweme);
        if (!TextUtils.equals(str3, "auto")) {
            str3 = null;
        }
        int i2 = this.e;
        String str4 = "";
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 != 4) {
                    str2 = "";
                } else {
                    str2 = "long_press";
                }
            } else {
                str2 = "outside_button";
            }
        } else {
            str2 = "inside_button";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", str2);
        eventMapBuilderNewBuilder.appendParam("enter_method", "published");
        Aweme aweme3 = this.k;
        if (aweme3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme3 = null;
        }
        String aid = aweme3.getAid();
        if (aid != null) {
            str4 = aid;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str4);
        eventMapBuilderNewBuilder.appendParam("to_status", visiblePermissionDesc);
        eventMapBuilderNewBuilder.appendParam("from_status", strLJJJI);
        Aweme aweme4 = this.k;
        if (aweme4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("is_meteormode", aweme4.isMeteor);
        eventMapBuilderNewBuilder.appendParam("exit_method", str3);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.f);
        Aweme aweme5 = this.k;
        if (aweme5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
        } else {
            aweme2 = aweme5;
        }
        eventMapBuilderNewBuilder.appendParam("is_new_story", C21629519e6.LJJJZ(aweme2) ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("select_privacy_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privatestatussetting.privacysettingdialog.PrivacySettingDialogHolderFragment", "com.ss.android.ugc.aweme.privatestatussetting.privacysettingdialog.PrivacySettingDialogHolderFragment", "onSelectPrivacySettingEvent", "(ILjava/lang/String;)V", "0");
    }

    public final void xV(Aweme aweme, boolean z) {
        Integer numValueOf;
        User curUser = AccountProxyService.userService().getCurUser();
        int i = 1;
        if (curUser != null && !curUser.canChangedXGPermission()) {
            return;
        }
        Aweme aweme2 = this.k;
        Integer numValueOf2 = null;
        if (aweme2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme2 = null;
        }
        if (!aweme2.isVideoHorizontal()) {
            return;
        }
        PrivacyConstants privacyConstants = PrivacyConstants.INSTANCE;
        Map<Integer, Integer> sXgPermissionRequestReflectMap = privacyConstants.getSXgPermissionRequestReflectMap();
        XiGuaBaseInfo xiGuaBaseInfo = aweme.xiguaBaseInfo;
        if (xiGuaBaseInfo != null) {
            numValueOf = Integer.valueOf(xiGuaBaseInfo.status);
        } else {
            numValueOf = null;
        }
        if (!sXgPermissionRequestReflectMap.containsKey(numValueOf)) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("item_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", AccountProxyService.userService().getCurUser().getUid());
        eventMapBuilderNewBuilder.appendParam("is_reedit", 1);
        eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
        eventMapBuilderNewBuilder.appendParam("status", z ? 1 : 0);
        AwemeStarAtlas starAtlasInfo = aweme.getStarAtlasInfo();
        if (starAtlasInfo == null || !starAtlasInfo.isDyStar()) {
            XiGuaBaseInfo xiGuaBaseInfo2 = aweme.xiguaBaseInfo;
            if (xiGuaBaseInfo2 != null && xiGuaBaseInfo2.starAltarType == 1) {
                i = 2;
            } else {
                i = 0;
            }
        }
        eventMapBuilderNewBuilder.appendParam("star_type", i);
        eventMapBuilderNewBuilder.appendParam("douyin_visibility", PrivacyPermissionService.LIZIZ.LJI(aweme));
        Map<Integer, String> sXgPermissionMobReflectMap = privacyConstants.getSXgPermissionMobReflectMap();
        XiGuaBaseInfo xiGuaBaseInfo3 = aweme.xiguaBaseInfo;
        if (xiGuaBaseInfo3 != null) {
            numValueOf2 = Integer.valueOf(xiGuaBaseInfo3.status);
        }
        String str = sXgPermissionMobReflectMap.get(numValueOf2);
        if (str == null) {
            str = "public";
        }
        eventMapBuilderNewBuilder.appendParam("xigua_visibility", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("douxi_visibility_type", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privatestatussetting.privacysettingdialog.PrivacySettingDialogHolderFragment", "com.ss.android.ugc.aweme.privatestatussetting.privacysettingdialog.PrivacySettingDialogHolderFragment", "reportXGPermissionEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Z)V", "0");
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int privateStatus;
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.k == null) {
            return;
        }
        C5669022u c5669022u = (C5669022u) ViewModelProviders.of(this).get(C5669022u.class);
        this.l = c5669022u;
        Aweme aweme = null;
        if (c5669022u == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mExcludeSettingViewModel");
            c5669022u = null;
        }
        c5669022u.a.observe(this, new AObjectS183S0100000_48(this, 71));
        Aweme aweme2 = this.k;
        if (aweme2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme2 = null;
        }
        AwemeStatus status = aweme2.getStatus();
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        Aweme aweme3 = this.k;
        if (aweme3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme3 = null;
        }
        if (privacyPermissionService.LJJL(aweme3)) {
            this.c = 146;
        } else {
            Aweme aweme4 = this.k;
            if (aweme4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme4 = null;
            }
            if (privacyPermissionService.LJJIJL(aweme4)) {
                this.c = C2255511D9u.LIZIZ.LIZIZ();
            } else {
                Aweme aweme5 = this.k;
                if (aweme5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                    aweme5 = null;
                }
                if (!privacyPermissionService.LJFF(aweme5)) {
                    if (status == null || !privacyPermissionService.LJIILIIL(Integer.valueOf(status.getPrivateStatus()))) {
                        Aweme aweme6 = this.k;
                        if (aweme6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                            aweme6 = null;
                        }
                        if (privacyPermissionService.LJIIJJI(aweme6)) {
                            this.c = 2;
                        } else {
                            Aweme aweme7 = this.k;
                            if (aweme7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                                aweme7 = null;
                            }
                            if (privacyPermissionService.LIZ(aweme7)) {
                                this.c = 1;
                            } else {
                                Aweme aweme8 = this.k;
                                if (aweme8 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                                    aweme8 = null;
                                }
                                if (privacyPermissionService.LJII(aweme8)) {
                                    this.c = 4;
                                } else {
                                    Aweme aweme9 = this.k;
                                    if (aweme9 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                                        aweme9 = null;
                                    }
                                    if (privacyPermissionService.LJJIJIL(aweme9)) {
                                        this.c = 5;
                                    } else {
                                        Aweme aweme10 = this.k;
                                        if (aweme10 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                                            aweme10 = null;
                                        }
                                        if (privacyPermissionService.LJJIJIIJIL(aweme10)) {
                                            this.c = 163;
                                        } else {
                                            Aweme aweme11 = this.k;
                                            if (aweme11 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                                                aweme11 = null;
                                            }
                                            if (privacyPermissionService.LJIJI(aweme11)) {
                                                this.c = 164;
                                            } else {
                                                Aweme aweme12 = this.k;
                                                if (aweme12 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                                                    aweme12 = null;
                                                }
                                                AwemeStatus status2 = aweme12.getStatus();
                                                if (status2 != null) {
                                                    privateStatus = status2.getPrivateStatus();
                                                } else {
                                                    privateStatus = -1;
                                                }
                                                this.c = privateStatus;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    if (status != null) {
                    }
                    this.c = 0;
                }
                if (status.getExcludeStatus() > 0) {
                    final C5669022u c5669022u2 = this.l;
                    if (c5669022u2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mExcludeSettingViewModel");
                        c5669022u2 = null;
                    }
                    Aweme aweme13 = this.k;
                    if (aweme13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                    } else {
                        aweme = aweme13;
                    }
                    String aid = aweme.getAid();
                    if (!CollectionUtils.isEmpty(c5669022u2.b)) {
                        c5669022u2.a.setValue(c5669022u2.b);
                    }
                    PublishPermissionApi.LIZ.getClass();
                    Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(PublishPermissionApi.class);
                    Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                    Observable<ExcludeUserResponse> observableObserveOn = ((PublishPermissionApi) objCreate).getExcludeUserList(0, aid).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                    Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
                    final Function1<ExcludeUserResponse, Unit> function1 = new Function1<ExcludeUserResponse, Unit>() { // from class: com.ss.android.ugc.aweme.privatestatussetting.privacysettingdialog.ExcludeSettingViewModel$getExcludeUser$disposable$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(ExcludeUserResponse excludeUserResponse) {
                            ExcludeUserResponse excludeUserResponse2 = excludeUserResponse;
                            if (excludeUserResponse2.status_code == 0) {
                                List<User> excludeUserList = excludeUserResponse2.getExcludeUserList();
                                if (excludeUserList != null) {
                                    C5669022u c5669022u3 = c5669022u2;
                                    ((ArrayList) c5669022u3.b).addAll(excludeUserList);
                                    c5669022u3.a.setValue(excludeUserList);
                                }
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("code: ");
                                sb.append(excludeUserResponse2.status_code);
                                sb.append(", msg: ");
                                sb.append(excludeUserResponse2.status_msg);
                                CrashlyticsWrapper.log(StringBuilderCache.release(sb));
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    Consumer<? super ExcludeUserResponse> consumer = new Consumer(function1) { // from class: X.024e
                        public final /* synthetic */ Function1 a;

                        {
                            Intrinsics.checkNotNullParameter(function1, "function");
                            this.a = function1;
                        }

                        @Override // io.reactivex.functions.Consumer
                        public final /* synthetic */ void accept(Object obj) {
                            this.a.invoke(obj);
                        }
                    };
                    final AFLambdaS356S0000000_4 aFLambdaS356S0000000_4 = AFLambdaS356S0000000_4.get$arr$(525);
                    c5669022u2.c.add(observableObserveOn.subscribe(consumer, new Consumer(aFLambdaS356S0000000_4) { // from class: X.024e
                        public final /* synthetic */ Function1 a;

                        {
                            Intrinsics.checkNotNullParameter(aFLambdaS356S0000000_4, "function");
                            this.a = aFLambdaS356S0000000_4;
                        }

                        @Override // io.reactivex.functions.Consumer
                        public final /* synthetic */ void accept(Object obj) {
                            this.a.invoke(obj);
                        }
                    }));
                    return;
                }
                this.c = 0;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n            初始化权限mPermission：");
        sb.append(this.c);
        sb.append("\n            ");
        CrashlyticsWrapper.log("PrivacyPermissionLog", StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
        if (isShowAdvanceSettingsForConsumer() || getMEnterFrom() == 1 || getMEnterFrom() == 0) {
            C2272281Dq3 c2272281Dq3 = C2272281Dq3.LIZIZ;
            Aweme aweme14 = this.k;
            if (aweme14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme14 = null;
            }
            if (c2272281Dq3.LIZJ(aweme14)) {
                if (this.k == null) {
                    removeFragment();
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("\n            展示权限弹窗mPermission：");
                sb2.append(this.c);
                sb2.append("\n            ");
                CrashlyticsWrapper.log("PrivacyPermissionLog", StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb2)));
                Aweme aweme15 = this.k;
                if (aweme15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                    aweme15 = null;
                }
                AwemeStatus status3 = aweme15.getStatus();
                if (status3 != null && status3.getExcludeStatus() > -1) {
                    z = true;
                } else {
                    z = false;
                }
                this.h = null;
                C2255421D9l.b = new WeakReference<>(this);
                IPrivacyPermissionService iPrivacyPermissionServiceLJJLIIIJJIZ = PrivacyPermissionServiceImpl.LJJLIIIJJIZ();
                FragmentActivity activity = getActivity();
                int i = this.e;
                int i2 = this.c;
                List<? extends User> list = this.n;
                Aweme aweme16 = this.k;
                if (aweme16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                    aweme16 = null;
                }
                String aid2 = aweme16.getAid();
                Aweme aweme17 = this.k;
                if (aweme17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                    aweme17 = null;
                }
                String str = this.f;
                boolean zLJIIZILJ = IPadCommonServiceDelegate.INSTANCE.LJIIZILJ();
                boolean hasScheduledPublish = getHasScheduledPublish();
                Aweme aweme18 = this.k;
                if (aweme18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                } else {
                    aweme = aweme18;
                }
                iPrivacyPermissionServiceLJJLIIIJJIZ.LJJJ(activity, new C2255641DAh(i, i2, 1, list, null, aid2, z, aweme17, str, "video_detail", null, false, false, c2272281Dq3.LIZJ(aweme), 0, false, null, null, false, null, zLJIIZILJ, hasScheduledPublish, false, false, false, false, null, 262126608), getArguments());
                return;
            }
        }
        showDialog();
    }

    /* JADX WARN: Code restructure failed: missing block: B:444:0x0721, code lost:
    
        if (r19 != 164) goto L445;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03e3 A[PHI: r9 r12
      0x03e3: PHI (r9v6 int) = (r9v5 int), (r9v5 int), (r9v7 int) binds: [B:339:0x05ae, B:347:0x05c4, B:248:0x03e1] A[DONT_GENERATE, DONT_INLINE]
      0x03e3: PHI (r12v7 int) = (r12v4 int), (r12v4 int), (r12v8 int) binds: [B:339:0x05ae, B:347:0x05c4, B:248:0x03e1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0608  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x06f2 A[PHI: r1
      0x06f2: PHI (r1v55 java.lang.String) = (r1v54 java.lang.String), (r1v69 java.lang.String) binds: [B:422:0x06ca, B:427:0x06f0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:430:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:470:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void uV(final int r19, boolean r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1926
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.privatestatussetting.privacysettingdialog.PrivacySettingDialogHolderFragment.uV(int, boolean):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0b16, viewGroup, false);
    }
}

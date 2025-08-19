package com.ss.android.ugc.aweme.im.sdk.searchshare;

import X.AbstractC397190Fb0;
import X.C0G0D;
import X.C1376610lom;
import X.C1723450uqC;
import X.C1754310vdy;
import X.C1838770xqC;
import X.C1839320xr5;
import X.C1842280xvr;
import X.C1842380xw1;
import X.C1842490xwC;
import X.C1848800y6N;
import X.C1854550yFe;
import X.C1855070yGU;
import Y.ACListenerS45S0100000_8;
import Y.ACListenerS73S0100000_36;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.coremedia.iso.boxes.UserBox;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.F2fCreateGroupClosePanelSettings;
import com.ss.android.ugc.aweme.im.business.huolongguo.settings.ABImShareHeaderDownGradeSettings;
import com.ss.android.ugc.aweme.im.business.huolongguo.settings.IMTaskEnterGroupSettings;
import com.ss.android.ugc.aweme.im.picker.monitor.ContactSelectPanelMonitor;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.utils.CreateGroupHelper;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.SelectGroupChatStatus;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.PitayaTaskInfo;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.exview.ImImageView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS34S0600000_8;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public class CreateGroupAndShareSelectV1Fragment extends CreateGroupAndShareSelectFragment implements ActivityStack.OnAppBackGroundListener {
    public LinearLayout V;
    public PitayaTaskInfo W;

    /* renamed from: X, reason: collision with root package name */
    public final Lazy f10852X = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 735));

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public int getLayoutResId() {
        return R.layout.__res_0x7f0d1806;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/searchshare/CreateGroupAndShareSelectV1Fragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CreateGroupAndShareSelectV1Fragment";
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViews() throws Resources.NotFoundException {
        super.initViews();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void YV() {
        super.YV();
        nW();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public View createEmptyView() {
        return super.createEmptyView();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final String NV() {
        int i = this.p;
        if (i != 51 && i != 53) {
            return null;
        }
        return GeckoXAdapter.DEFAULT_BUCKET_ID;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean aW() {
        int i = this.p;
        if (i != 51 && i != 53) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean fW() {
        int i = this.p;
        if (i != 51 && i != 53) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        ActivityStack.removeAppBackGroundListener(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onSearchViewClickGetFocus() {
        C1848800y6N.LJJIJIL();
        PlatformAbility.LIZIZ.getGold().LJII();
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
        if (this.W != null) {
            C1855070yGU.LIZIZ.LJ().LIZJ(this.W);
            this.W = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void updateTitleBar() throws Resources.NotFoundException {
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null && enterRelationParams.b2 == 1) {
            ImTextTitleBar titleBar = getTitleBar();
            if (titleBar != null) {
                titleBar.setVisibility(0);
            }
        } else {
            ImTextTitleBar titleBar2 = getTitleBar();
            if (titleBar2 != null) {
                titleBar2.setVisibility(8);
            }
        }
        vW();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009f A[Catch: all -> 0x00cd, TryCatch #0 {all -> 0x00cd, blocks: (B:32:0x009f, B:34:0x00a7, B:38:0x00bc, B:40:0x00c2, B:42:0x00c8, B:19:0x0063, B:21:0x0069, B:23:0x0071, B:27:0x0086, B:29:0x008c, B:31:0x0092), top: B:52:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void vW() throws android.content.res.Resources.NotFoundException {
        /*
            r8 = this;
            android.widget.TextView r6 = r8.E
            if (r6 != 0) goto L5
            return
        L5:
            android.content.Context r0 = r8.getContext()
            if (r0 != 0) goto Lc
            return
        Lc:
            X.0Fb0 r0 = r8.UV()
            int r4 = r0.ql1()
            int r0 = r8.mW()
            r1 = 1
            r7 = 0
            if (r4 < r0) goto L61
            r0 = 1
        L1d:
            r6.setEnabled(r0)
            boolean r0 = r6.isEnabled()
            if (r0 == 0) goto L49
            r0 = 2131245191(0x7f083887, float:1.8106851E38)
            r6.setBackgroundResource(r0)
            android.content.Context r2 = r8.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r0 = 2131099796(0x7f060094, float:1.7811955E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r2, r0)
            r6.setTextColor(r0)
        L3d:
            boolean r0 = r6.isEnabled()
            java.lang.String r2 = "list"
            r5 = 2131838078(0x7f11447e, float:1.930937E38)
            if (r0 == 0) goto L9f
            goto L63
        L49:
            r0 = 2131245190(0x7f083886, float:1.810685E38)
            r6.setBackgroundResource(r0)
            android.content.Context r2 = r8.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r0 = 2131100039(0x7f060187, float:1.7812448E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r2, r0)
            r6.setTextColor(r0)
            goto L3d
        L61:
            r0 = 0
            goto L1d
        L63:
            int r0 = r8.mW()     // Catch: java.lang.Throwable -> Lcd
            if (r4 <= r0) goto L9f
            java.lang.String r0 = r8.f10851t     // Catch: java.lang.Throwable -> Lcd
            boolean r0 = android.text.TextUtils.equals(r0, r2)     // Catch: java.lang.Throwable -> Lcd
            if (r0 != 0) goto L83
            kotlin.Lazy r0 = r8.f10852X     // Catch: java.lang.Throwable -> Lcd
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> Lcd
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> Lcd
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto L83
            r3 = 2131839955(0x7f114bd3, float:1.9313176E38)
            goto L86
        L83:
            r3 = 2131836012(0x7f113c6c, float:1.9305179E38)
        L86:
            android.content.Context r0 = r8.getContext()     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto Led
            android.content.res.Resources r2 = r0.getResources()     // Catch: java.lang.Throwable -> Lcd
            if (r2 == 0) goto Led
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> Lcd
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> Lcd
            r1[r7] = r0     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = r2.getString(r3, r1)     // Catch: java.lang.Throwable -> Lcd
            goto Le9
        L9f:
            java.lang.String r0 = r8.f10851t     // Catch: java.lang.Throwable -> Lcd
            boolean r0 = android.text.TextUtils.equals(r0, r2)     // Catch: java.lang.Throwable -> Lcd
            if (r0 != 0) goto Lb9
            kotlin.Lazy r0 = r8.f10852X     // Catch: java.lang.Throwable -> Lcd
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> Lcd
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> Lcd
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto Lb9
            r1 = 2131839953(0x7f114bd1, float:1.9313172E38)
            goto Lbc
        Lb9:
            r1 = 2131838078(0x7f11447e, float:1.930937E38)
        Lbc:
            android.content.Context r0 = r8.getContext()     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto Led
            android.content.res.Resources r0 = r0.getResources()     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto Led
            java.lang.String r0 = r0.getString(r1)     // Catch: java.lang.Throwable -> Lcd
            goto Le9
        Lcd:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.i.sd.sea7.cre38"
            java.lang.String r0 = "gcgrbtte"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            android.content.Context r0 = r8.getContext()
            if (r0 == 0) goto Led
            android.content.res.Resources r0 = r0.getResources()
            if (r0 == 0) goto Led
            java.lang.String r0 = r0.getString(r5)
        Le9:
            r6.setText(r0)
            return
        Led:
            r0 = 0
            goto Le9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectV1Fragment.vW():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c1  */
    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View createHeaderView() {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectV1Fragment.createHeaderView():android.view.View");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public void dW() {
        boolean z;
        Boolean boolValueOf;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Long longOrNull;
        IMUser iMUser;
        String uid;
        Bundle bundle;
        String string;
        String string2;
        Bundle bundle2;
        Long lValueOf;
        boolean enterChatWithFloatMode;
        gW();
        FragmentActivity activity = getActivity();
        if (activity != null && activity.isFinishing()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            CrashlyticsWrapper.log(4, "CreateGroupAndShareSelectFragment", "onTitlebarRightClick isFinishing now,just return!");
        }
        List<IMContact> value = UV().f1555m.getValue();
        if (value == null) {
            value = new ArrayList<>();
        }
        if (UV().v == null) {
            EnterRelationParams enterRelationParams = this.k;
            String str6 = null;
            if (enterRelationParams != null) {
                ChatEnterParams chatEnterParams = enterRelationParams.n;
                if (chatEnterParams != null) {
                    enterChatWithFloatMode = chatEnterParams.getEnterChatWithFloatMode();
                } else {
                    enterChatWithFloatMode = false;
                }
                boolValueOf = Boolean.valueOf(enterChatWithFloatMode);
            } else {
                boolValueOf = null;
            }
            ALambdaS920S0100000_36 aLambdaS920S0100000_36 = new ALambdaS920S0100000_36(this, 409);
            showRequestLoading();
            String str7 = this.f10851t;
            EnterRelationParams enterRelationParams2 = this.k;
            if (enterRelationParams2 != null) {
                str = enterRelationParams2.F;
            } else {
                str = null;
            }
            C1854550yFe.LJJJLZIJ(str7, str);
            PlatformAbility.LIZIZ.getGold().LJIIIZ();
            HashMap map = new HashMap();
            if (this.p == 51) {
                map.put("pitaya_create_group_type", "create_from_im_panel");
                EnterRelationParams enterRelationParams3 = this.k;
                if (enterRelationParams3 != null && (lValueOf = Long.valueOf(enterRelationParams3.M)) != null && lValueOf.longValue() != -1) {
                    map.put("chat_game_type", C1842380xw1.LIZ(lValueOf));
                    map.put("task_type", lValueOf.toString());
                }
            }
            EnterRelationParams enterRelationParams4 = this.k;
            if (enterRelationParams4 != null && (bundle = enterRelationParams4.H0) != null && (string = bundle.getString("show_reason")) != null && StringExtKt.isNotNullOrEmpty(string)) {
                EnterRelationParams enterRelationParams5 = this.k;
                if (enterRelationParams5 != null && (bundle2 = enterRelationParams5.H0) != null) {
                    string2 = bundle2.getString("show_reason");
                } else {
                    string2 = null;
                }
                map.put("show_reason", string2);
            }
            map.put("if_with_share_album", "0");
            CreateGroupHelper createGroupHelper = C1754310vdy.LIZ;
            CreateGroupParams createGroupParams = new CreateGroupParams();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
            for (IMContact iMContact : value) {
                if ((iMContact instanceof IMUser) && (iMUser = (IMUser) iMContact) != null && (uid = iMUser.getUid()) != null) {
                    longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid);
                } else {
                    longOrNull = null;
                }
                arrayList.add(Long.valueOf(C0G0D.LJII(longOrNull)));
            }
            createGroupParams.addUserIdList(arrayList);
            EnterRelationParams enterRelationParams6 = this.k;
            if (enterRelationParams6 != null) {
                str2 = enterRelationParams6.F;
            } else {
                str2 = null;
            }
            if (Intrinsics.areEqual(str2, "homepage_familiar")) {
                EnterRelationParams enterRelationParams7 = this.k;
                if (enterRelationParams7 != null) {
                    str5 = enterRelationParams7.E;
                } else {
                    str5 = null;
                }
                if (Intrinsics.areEqual(str5, "create_group_card")) {
                    createGroupParams.setCreateSource("17");
                }
            }
            Pair[] pairArr = new Pair[5];
            EnterRelationParams enterRelationParams8 = this.k;
            if (enterRelationParams8 != null) {
                str3 = enterRelationParams8.F;
            } else {
                str3 = null;
            }
            pairArr[0] = TuplesKt.to("enter_from", str3);
            EnterRelationParams enterRelationParams9 = this.k;
            if (enterRelationParams9 != null) {
                str4 = enterRelationParams9.E;
            } else {
                str4 = null;
            }
            pairArr[1] = TuplesKt.to("enter_method", str4);
            pairArr[2] = TuplesKt.to("call_from", "CreateGroupAndShareSelectV1Fragment");
            pairArr[3] = TuplesKt.to("qos_type", "create_group_panel");
            pairArr[4] = TuplesKt.to(UserBox.TYPE, this.F);
            createGroupParams.setMobTechnicalExt(MapsKt__MapsKt.mapOf(pairArr));
            EnterRelationParams enterRelationParams10 = this.k;
            if (enterRelationParams10 != null) {
                str6 = enterRelationParams10.F;
            }
            createGroupParams.setFrom(str6);
            createGroupParams.setShowGroupPasswordCard(true);
            createGroupParams.setCallbackForInner(new ALambdaS34S0600000_8(this, (CreateGroupAndShareSelectV1Fragment) aLambdaS920S0100000_36, (Function1<? super Conversation, Unit>) createGroupParams, (CreateGroupParams) value, (List<? extends IMContact>) map, (HashMap<String, String>) boolValueOf, (Boolean) 1));
            createGroupHelper.getClass();
            CreateGroupHelper.LIZ(createGroupParams);
            return;
        }
        hW(value, new ALambdaS920S0100000_36(this, 410));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public /* bridge */ /* synthetic */ AbstractC397190Fb0 IV(FragmentActivity fragmentActivity) {
        return IV(fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
        PlatformAbility.LIZIZ.getGold().LJ();
    }

    @Subscribe(sticky = false)
    public final void onCreateCommandEvent(C1842490xwC event) {
        PitayaTaskInfo pitayaTaskInfo;
        Bundle bundle;
        Intrinsics.checkNotNullParameter(event, "event");
        EnterRelationParams enterRelationParams = this.k;
        Serializable serializable = null;
        if (enterRelationParams != null && (bundle = enterRelationParams.H0) != null) {
            serializable = bundle.getSerializable("im_incentive_task_info");
        }
        if ((serializable instanceof PitayaTaskInfo) && (pitayaTaskInfo = (PitayaTaskInfo) serializable) != null) {
            this.W = pitayaTaskInfo;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberLoaded(List<? extends IMContact> list) {
        String str;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        super.onMemberLoaded(list);
        uW(this.g);
        tW(this.g);
        sW(this.g);
        if (C1838770xqC.LIZ()) {
            EnterRelationParams enterRelationParams = this.k;
            if (enterRelationParams != null) {
                str = enterRelationParams.E;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "list") && (view = this.g) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qgz)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS45S0100000_8(this, 68));
                ImImageView imImageView = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.be1);
                if (imImageView != null) {
                    imImageView.setImageResource(R.drawable.im_ic_fansgroup_new);
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.si5);
                if (textView != null) {
                    textView.setText(R.string.__res_0x7f11441d);
                }
            }
        }
        if (list != null && !list.isEmpty()) {
            LinearLayout linearLayout = this.V;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = this.V;
        if (linearLayout2 == null) {
            return;
        }
        linearLayout2.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void sW(android.view.View r5) {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.im.service.model.EnterRelationParams r0 = r4.k
            r3 = 0
            if (r0 == 0) goto L57
            boolean r1 = r0.f
            r0 = 1
            if (r1 != r0) goto L57
        La:
            r1 = 2131375633(0x7f0a3611, float:1.837142E38)
            if (r0 == 0) goto L47
            if (r5 == 0) goto L46
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r1)
            if (r2 == 0) goto L46
            r0 = 2131365285(0x7f0a0da5, float:1.835043E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            com.ss.android.ugc.exview.ImImageView r1 = (com.ss.android.ugc.exview.ImImageView) r1
            if (r1 == 0) goto L28
            r0 = 2131245758(0x7f083abe, float:1.8108001E38)
            r1.setImageResource(r0)
        L28:
            r0 = 2131393134(0x7f0a7a6e, float:1.8406915E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            if (r1 == 0) goto L39
            r0 = 2131839269(0x7f114925, float:1.9311785E38)
            r1.setText(r0)
        L39:
            r2.setVisibility(r3)
            Y.ACListenerS73S0100000_36 r1 = new Y.ACListenerS73S0100000_36
            r0 = 55
            r1.<init>(r4, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L46:
            return
        L47:
            android.view.View r0 = r4.g
            if (r0 == 0) goto L46
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r1)
            if (r1 == 0) goto L46
            r0 = 8
            r1.setVisibility(r0)
            return
        L57:
            r0 = 0
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectV1Fragment.sW(android.view.View):void");
    }

    @Subscribe(sticky = false, threadMode = ThreadMode.MAIN)
    public final void onEnableImBannerDismissEvent(C1376610lom event) {
        String name;
        Intrinsics.checkNotNullParameter(event, "event");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(event.LIZ);
        if (conversationLJII != null) {
            Callback<C1842280xvr> callback = this.M;
            if (callback != null) {
                C1842280xvr c1842280xvr = new C1842280xvr();
                c1842280xvr.LIZ = SelectGroupChatStatus.F2F_CREATE.getValue();
                String conversationId = conversationLJII.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                c1842280xvr.LIZJ(conversationId);
                ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
                if (coreInfo == null || (name = coreInfo.getName()) == null) {
                    name = "";
                }
                c1842280xvr.LIZLLL(name);
                c1842280xvr.LJ(String.valueOf(conversationLJII.getConversationShortId()));
                c1842280xvr.LIZIZ(ConversationExtKt.LJJJJ(conversationLJII));
                callback.run(c1842280xvr);
            }
        } else {
            Callback<C1842280xvr> callback2 = this.M;
            if (callback2 != null) {
                C1842280xvr c1842280xvr2 = new C1842280xvr();
                c1842280xvr2.LIZ = SelectGroupChatStatus.F2F_CREATE.getValue();
                String str = event.LIZ;
                if (str != null) {
                    c1842280xvr2.LIZJ(str);
                    c1842280xvr2.LJ(str);
                    c1842280xvr2.LIZIZ("0");
                }
                callback2.run(c1842280xvr2);
            }
        }
        int i = this.p;
        if (i == 51 || i == 53 || ((Boolean) F2fCreateGroupClosePanelSettings.LIZ.getValue()).booleanValue()) {
            EventBusWrapper.post(new C1839320xr5());
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
            this.K = true;
        }
    }

    public final void tW(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String string;
        Bundle bundle;
        EnterRelationParams enterRelationParams = this.k;
        boolean z = true;
        if ((enterRelationParams == null || enterRelationParams.g) && view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j7r)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS73S0100000_36(this, 56));
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            EnterRelationParams enterRelationParams2 = this.k;
            if (enterRelationParams2 != null && (bundle = enterRelationParams2.H0) != null) {
                string = bundle.getString("im_face_to_face_tips");
                if (string != null && string.length() != 0) {
                    z = false;
                }
            } else {
                string = null;
            }
            if (z) {
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._0l2_res_0x7f0aad4a);
                if (textView != null) {
                    textView.setText("");
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._0l2_res_0x7f0aad4a);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                }
            } else {
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._0l2_res_0x7f0aad4a);
                if (textView2 != null) {
                    textView2.setText(string);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._0l2_res_0x7f0aad4a);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                }
            }
            ImImageView imImageView = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.be1);
            if (imImageView != null) {
                imImageView.setImageResource(R.drawable.im_ic_share_face_2_face);
            }
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.si5);
            if (textView3 != null) {
                textView3.setText(R.string.__res_0x7f111245);
            }
        }
    }

    public final void uW(View view) {
        final boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i = this.p;
        if ((i == 51 || i == 53) && Intrinsics.areEqual(IMTaskEnterGroupSettings.LIZ().getDisableWechat(), ProfileManager.VERSION)) {
            return;
        }
        int i2 = this.p;
        if ((i2 == 51 || i2 == 53) && ABImShareHeaderDownGradeSettings.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j7t)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: X.0xqb
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1839020xqb.class.getName());
                        LIZ(this, view2);
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:41:0x00a4  */
                /* JADX WARN: Removed duplicated region for block: B:45:0x00ad  */
                /* JADX WARN: Removed duplicated region for block: B:48:0x00b2  */
                /* JADX WARN: Removed duplicated region for block: B:51:0x00ce  */
                /* JADX WARN: Removed duplicated region for block: B:54:0x00d5  */
                /* JADX WARN: Removed duplicated region for block: B:56:0x00e0  */
                /* JADX WARN: Removed duplicated region for block: B:57:0x00e2  */
                /* JADX WARN: Removed duplicated region for block: B:58:0x00e4  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void LIZ(X.ViewOnClickListenerC1839020xqb r16, android.view.View r17) {
                    /*
                        Method dump skipped, instructions count: 345
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1839020xqb.LIZ(X.0xqb, android.view.View):void");
                }
            });
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            if (z) {
                ImImageView imImageView = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.be1);
                if (imImageView != null) {
                    imImageView.setImageResource(R.drawable.im_ic_share_wechat_downgrade);
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.si5);
                if (textView != null) {
                    textView.setText("去邀请站外朋友");
                    return;
                }
                return;
            }
            ImImageView imImageView2 = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.be1);
            if (imImageView2 != null) {
                imImageView2.setImageResource(R.drawable.im_ic_share_wechat_new);
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.si5);
            if (textView2 == null) {
                return;
            }
            textView2.setText(R.string.__res_0x7f1149ee);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null && enterRelationParams.P == 0) {
            enterRelationParams.P = (int) (UIUtils.getScreenHeight(getContext()) * 0.73f);
        }
        super.onViewCreated(view, bundle);
        ContactSelectPanelMonitor.LJI();
        ActivityStack.addAppBackGroundListener(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void latestSelectContactCallback(IMContact iMContact, int i, boolean z, boolean z2) {
        String str;
        if (z) {
            if (z2) {
                str = "select";
            } else {
                str = "cancel";
            }
            C1848800y6N.LJJIJL(i, str);
        }
    }
}

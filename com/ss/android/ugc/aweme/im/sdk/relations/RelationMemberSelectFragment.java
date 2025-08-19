package com.ss.android.ugc.aweme.im.sdk.relations;

import X.AbstractC397190Fb0;
import X.C0G0D;
import X.C0K4F;
import X.C1030470coU;
import X.C1084600eDn;
import X.C1105004Dt;
import X.C1105104Du;
import X.C16ET;
import X.C1726060uuP;
import X.C1740710vI2;
import X.C1748690vUu;
import X.C1748700vUv;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1842670xwU;
import X.C1844280xz5;
import X.C1845760y1T;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C559630LqQ;
import X.InterfaceC559030LpS;
import Y.ACListenerS73S0100000_36;
import Y.AObjectS148S0100000_8;
import Y.AObjectS173S0100000_36;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.PowerManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.business.openplatform.wrapper.ThirdShareParamsStub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.proto.ConversationType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.keyboard.KeyBoardObservable;
import com.ss.android.ugc.aweme.common.keyboard.MeasureLinearLayout;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.im.sdk.group.PreloadGroupListManager;
import com.ss.android.ugc.aweme.im.sdk.relations.RelationMemberSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.model.HotSoonRelationNotice;
import com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.share.panel.ShareSendEmojiPanel;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelTextConfigExp;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class RelationMemberSelectFragment extends BaseSelectFragment<RelationMemberListViewModel> implements ActivityStack.OnAppBackGroundListener {
    public C1842670xwU B;
    public RelationSelectShareDelegate C;
    public String D;
    public Bundle E;
    public boolean F;
    public ITipParams G;
    public SharePackage u;
    public List<? extends SharePackage> v;
    public BaseContent w;
    public LinkedHashSet<IMContact> x;
    public LinkedHashSet<IMContact> y;
    public boolean z;
    public Map<Integer, View> s = new LinkedHashMap();

    /* renamed from: t, reason: collision with root package name */
    public int f10795t = -1;
    public final Lazy A = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(259));

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "relation_member_select";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean JV() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean MV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final int getLayoutResId() {
        return R.layout.__res_0x7f0d183e;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/relations/RelationMemberSelectFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "RelationMemberSelectFragment";
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void _$_clearFindViewByIdCache() {
        this.s.clear();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean handleOnResume() {
        if (UV().sl1()) {
            return true;
        }
        return false;
    }

    public final boolean jW() {
        ShareWebContent.ImExtra imExtra;
        SharePackage sharePackage = this.u;
        if (sharePackage != null && (imExtra = (ShareWebContent.ImExtra) C0K4F.LIZIZ(ShareWebContent.ImExtra.class, sharePackage.getExtras().getString("im_extra"))) != null) {
            return imExtra.forbidGroupChat;
        }
        return false;
    }

    public final boolean lW() {
        String itemType;
        SharePackage sharePackage = this.u;
        if (sharePackage != null) {
            itemType = sharePackage.getItemType();
        } else {
            itemType = null;
        }
        return Intrinsics.areEqual(itemType, "game_share_invite");
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        RelationSelectShareDelegate relationSelectShareDelegate = this.C;
        if (relationSelectShareDelegate != null) {
            KeyBoardObservable keyBoardObservable = relationSelectShareDelegate.i.getKeyBoardObservable();
            ShareSendEmojiPanel shareSendEmojiPanel = relationSelectShareDelegate.n;
            if (shareSendEmojiPanel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shareSendEmojiPanel");
                shareSendEmojiPanel = null;
            }
            keyBoardObservable.unRegister(shareSendEmojiPanel);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        RelationSelectShareDelegate relationSelectShareDelegate = this.C;
        if (relationSelectShareDelegate != null) {
            KeyBoardObservable keyBoardObservable = relationSelectShareDelegate.i.getKeyBoardObservable();
            ShareSendEmojiPanel shareSendEmojiPanel = relationSelectShareDelegate.n;
            if (shareSendEmojiPanel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shareSendEmojiPanel");
                shareSendEmojiPanel = null;
            }
            keyBoardObservable.register(shareSendEmojiPanel);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void showEmptyView() {
        super.showEmptyView();
        RelationSelectShareDelegate relationSelectShareDelegate = this.C;
        if (relationSelectShareDelegate != null) {
            relationSelectShareDelegate.c.setVisibility(8);
            ShareSendEmojiPanel shareSendEmojiPanel = relationSelectShareDelegate.n;
            if (shareSendEmojiPanel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shareSendEmojiPanel");
                shareSendEmojiPanel = null;
            }
            shareSendEmojiPanel.hideKeyboard(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void cW() {
        String simpleName;
        super.cW();
        C1842670xwU c1842670xwU = this.B;
        if (c1842670xwU != null) {
            RelationPanelData relationPanelData = new RelationPanelData();
            relationPanelData.setShareStatus(3);
            c1842670xwU.run(relationPanelData);
        }
        SharePackage sharePackage = this.u;
        if (sharePackage != null && CommonExtKt.LJJJIL(sharePackage)) {
            IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
            FragmentActivity activity = getActivity();
            if (activity != null) {
                simpleName = activity.getClass().getSimpleName();
            } else {
                simpleName = null;
            }
            proxy.sendShareOverEvent(simpleName, -1);
        }
        mW("cancel");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void dW() {
        gW();
        if (UV().rl1()) {
            C1845760y1T.LJII(getContext(), UV().pl1(), UV().v, UV().w, new Callback() { // from class: X.0xwT
                @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                public final void run(Object obj) {
                    FragmentActivity activity;
                    int i;
                    Boolean bool = (Boolean) obj;
                    C1842670xwU c1842670xwU = this.LIZ.B;
                    if (c1842670xwU != null) {
                        RelationPanelData relationPanelData = new RelationPanelData();
                        if (bool.booleanValue()) {
                            i = 1;
                        } else {
                            i = 2;
                        }
                        relationPanelData.setShareStatus(i);
                        c1842670xwU.run(relationPanelData);
                    }
                    if (bool.booleanValue() && (activity = this.LIZ.getActivity()) != null) {
                        activity.finish();
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final boolean handleBackPressed() {
        SharePackage sharePackage;
        String simpleName;
        boolean zHandleBackPressed = super.handleBackPressed();
        C1842670xwU c1842670xwU = this.B;
        if (c1842670xwU != null) {
            RelationPanelData relationPanelData = new RelationPanelData();
            relationPanelData.setShareStatus(3);
            c1842670xwU.run(relationPanelData);
        }
        if (!zHandleBackPressed && (sharePackage = this.u) != null && CommonExtKt.LJJJIL(sharePackage)) {
            IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
            FragmentActivity activity = getActivity();
            if (activity != null) {
                simpleName = activity.getClass().getSimpleName();
            } else {
                simpleName = null;
            }
            proxy.sendShareOverEvent(simpleName, -1);
        }
        return zHandleBackPressed;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        Bundle extras;
        super.onDestroy();
        RelationSelectShareDelegate relationSelectShareDelegate = this.C;
        if (relationSelectShareDelegate != null) {
            SharePackage sharePackage = relationSelectShareDelegate.e;
            if (sharePackage != null && (extras = sharePackage.getExtras()) != null && extras.getBoolean("is_ldi")) {
                PlatformAbility.LIZIZ.getRelation().LIZJ();
            }
            relationSelectShareDelegate.r.destroy();
        }
        ActivityStack.removeAppBackGroundListener(this);
        if (UV().f == 1) {
            PreloadGroupListManager.LIZ("RelationMemberSelectFragment", false);
        }
        this.F = false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final String getTitle() throws Resources.NotFoundException {
        SharePackage sharePackage;
        String itemType;
        Bundle extras;
        SharePackage sharePackage2 = this.u;
        if ((sharePackage2 == null || !sharePackage2.isFeedLiveShare()) && ((sharePackage = this.u) == null || (extras = sharePackage.getExtras()) == null || !extras.getBoolean("is_ldi"))) {
            SharePackage sharePackage3 = this.u;
            if (sharePackage3 != null) {
                itemType = sharePackage3.getItemType();
            } else {
                itemType = null;
            }
            if (!Intrinsics.areEqual(itemType, "cloud_game_invite") && !lW()) {
                String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114c4a);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return ImSharePanelTextConfigExp.LIZIZ(string, ImSharePanelTextConfigExp.LIZ().LJI());
            }
        }
        String string2 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113fe0);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        String simpleName;
        Object systemService;
        SharePackage sharePackage = this.u;
        if (sharePackage != null && CommonExtKt.LJJJIL(sharePackage)) {
            IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
            FragmentActivity activity = getActivity();
            Boolean boolValueOf = null;
            if (activity != null) {
                simpleName = activity.getClass().getSimpleName();
            } else {
                simpleName = null;
            }
            proxy.sendShareOverEvent(simpleName, 3);
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.finish();
            }
            Context context = getContext();
            if (context != null) {
                systemService = context.getSystemService("power");
            } else {
                systemService = null;
            }
            PowerManager powerManager = (PowerManager) systemService;
            if (powerManager != null) {
                boolValueOf = Boolean.valueOf(powerManager.isScreenOn());
            }
            if (C1754270vdu.LIZ().getProxy() != null && Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                C16ET c16etLIZ = C1726060uuP.LIZ("aweme://main", "relation_member_select_screen_on");
                c16etLIZ.LIZJ.addFlags(67108864);
                c16etLIZ.LJFF = "smart_router";
                c16etLIZ.LIZ = new WeakReference<>(C1740710vI2.LIZJ());
                c16etLIZ.LIZIZ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViewModel() {
        Object systemService;
        super.initViewModel();
        if (this.f10795t != -1) {
            UV().vl1(this.f10795t);
        }
        LinkedHashSet<IMContact> linkedHashSet = this.x;
        if (linkedHashSet != null) {
            UV().Gl1(CollectionsKt___CollectionsKt.toList(linkedHashSet));
        }
        LinkedHashSet<IMContact> linkedHashSet2 = this.y;
        if (linkedHashSet2 != null) {
            RelationMemberListViewModel relationMemberListViewModelUV = UV();
            List<? extends IMContact> list = CollectionsKt___CollectionsKt.toList(linkedHashSet2);
            relationMemberListViewModelUV.getClass();
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            relationMemberListViewModelUV.K = list;
        }
        UV().o.observe(this, new AObjectS173S0100000_36(this, 54));
        if (UV().f == 1) {
            PreloadGroupListManager.LIZ("RelationMemberSelectFragment", true);
        }
        Context context = getContext();
        if (context != null) {
            systemService = context.getSystemService("accessibility");
        } else {
            systemService = null;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            ((LiveData) UV().N.getValue()).observe(this, new AObjectS148S0100000_8(this, 10));
        }
    }

    public final List<Pair<Integer, Integer>> hW() {
        int i;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        Pair<List<String>, List<Integer>> value = UV().j.getValue();
        if (value == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int iIndexOf = value.getFirst().indexOf("recent");
        if (iIndexOf != -1) {
            Integer num = (Integer) CollectionsKt___CollectionsKt.getOrNull(value.getSecond(), iIndexOf);
            if (num != null) {
                iIntValue3 = num.intValue();
            } else {
                iIntValue3 = 0;
            }
            Iterator<Integer> it = new IntRange(0, iIndexOf).iterator();
            i = 0;
            while (it.hasNext()) {
                Integer num2 = (Integer) CollectionsKt___CollectionsKt.getOrNull(value.getSecond(), ((IntIterator) it).nextInt());
                if (num2 != null) {
                    iIntValue4 = num2.intValue();
                } else {
                    iIntValue4 = 0;
                }
                i += iIntValue4;
            }
            arrayList.add(TuplesKt.to(Integer.valueOf(i - iIntValue3), Integer.valueOf(i)));
        } else {
            arrayList.add(TuplesKt.to(0, 0));
            i = 0;
        }
        int iIndexOf2 = value.getFirst().indexOf("Friend");
        if (iIndexOf2 != -1) {
            Integer num3 = (Integer) CollectionsKt___CollectionsKt.getOrNull(value.getSecond(), iIndexOf2);
            if (num3 != null) {
                iIntValue = num3.intValue();
            } else {
                iIntValue = 0;
            }
            Iterator<Integer> it2 = new IntRange(0, iIndexOf2).iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                Integer num4 = (Integer) CollectionsKt___CollectionsKt.getOrNull(value.getSecond(), ((IntIterator) it2).nextInt());
                if (num4 != null) {
                    iIntValue2 = num4.intValue();
                } else {
                    iIntValue2 = 0;
                }
                i2 += iIntValue2;
            }
            arrayList.add(TuplesKt.to(Integer.valueOf(i2 - iIntValue), Integer.valueOf(i2)));
            if (i2 > i) {
                i = i2;
            }
        } else {
            arrayList.add(TuplesKt.to(0, 0));
        }
        Iterator<T> it3 = value.getSecond().iterator();
        int iIntValue5 = 0;
        while (it3.hasNext()) {
            iIntValue5 += ((Number) it3.next()).intValue();
        }
        if (i >= 0 && i < iIntValue5) {
            arrayList.add(TuplesKt.to(Integer.valueOf(i), Integer.valueOf(iIntValue5)));
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initParams() {
        ShareWebContent.ImExtra imExtra;
        Object serializable;
        LinkedHashSet<IMContact> linkedHashSet;
        Bundle extras;
        SharePackage sharePackage;
        super.initParams();
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null) {
            Intrinsics.checkNotNull(enterRelationParams);
            this.p = enterRelationParams.d;
            EnterRelationParams enterRelationParams2 = this.k;
            Intrinsics.checkNotNull(enterRelationParams2);
            this.f10795t = enterRelationParams2.z;
            EnterRelationParams enterRelationParams3 = this.k;
            Intrinsics.checkNotNull(enterRelationParams3);
            this.x = enterRelationParams3.x;
            EnterRelationParams enterRelationParams4 = this.k;
            Intrinsics.checkNotNull(enterRelationParams4);
            this.y = enterRelationParams4.w;
            EnterRelationParams enterRelationParams5 = this.k;
            Intrinsics.checkNotNull(enterRelationParams5);
            this.z = enterRelationParams5.o;
            EnterRelationParams enterRelationParams6 = this.k;
            Intrinsics.checkNotNull(enterRelationParams6);
            enterRelationParams6.H0.getBoolean("key_share_in_voip_room", false);
            EnterRelationParams enterRelationParams7 = this.k;
            Intrinsics.checkNotNull(enterRelationParams7);
            this.u = enterRelationParams7.b;
            EnterRelationParams enterRelationParams8 = this.k;
            Intrinsics.checkNotNull(enterRelationParams8);
            this.E = enterRelationParams8.f10893X;
            EnterRelationParams enterRelationParams9 = this.k;
            Intrinsics.checkNotNull(enterRelationParams9);
            List<? extends SharePackage> list = enterRelationParams9.h;
            this.v = list;
            BaseContent baseContent = null;
            if (this.u == null && C1748690vUu.LIZIZ(list)) {
                List<? extends SharePackage> list2 = this.v;
                if (list2 != null) {
                    sharePackage = (SharePackage) CollectionsKt___CollectionsKt.getOrNull(list2, 0);
                } else {
                    sharePackage = null;
                }
                this.u = sharePackage;
            }
            SharePackage sharePackage2 = this.u;
            if (sharePackage2 != null) {
                if (this.w == null) {
                    new C1854550yFe();
                    C1854550yFe.LLILZ(sharePackage2, null, true, false, "");
                } else {
                    new C1854550yFe();
                    C1854550yFe.LLILZ(sharePackage2, null, true, false, "chat_forward");
                }
                ThirdShareParamsStub thirdShareParamsStubLJIIIIZZ = PlatformAbility.LIZIZ.getOpenPlatform().LJIIIIZZ(sharePackage2.getExtras());
                if (thirdShareParamsStubLJIIIIZZ != null) {
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJJIFFI("client_key", thirdShareParamsStubLJIIIIZZ.getClientKey());
                    C1866710yZG.LJFF("dysdk_im_panel_show", c1849320y7D.builder());
                }
                this.D = sharePackage2.getExtras().getString("im_share_notice_text");
            }
            SharePackage sharePackage3 = this.u;
            if (sharePackage3 != null && (extras = sharePackage3.getExtras()) != null) {
                serializable = extras.getSerializable("share_cur_content");
            } else {
                serializable = null;
            }
            if (serializable instanceof BaseContent) {
                baseContent = (BaseContent) serializable;
            }
            this.w = baseContent;
            EnterRelationParams enterRelationParams10 = this.k;
            Intrinsics.checkNotNull(enterRelationParams10);
            BaseContent.wrapForward(this.w, enterRelationParams10.H);
            LinkedHashSet<IMContact> linkedHashSet2 = this.x;
            if (linkedHashSet2 != null) {
                Iterator<IMContact> it = linkedHashSet2.iterator();
                while (it.hasNext()) {
                    IMContact next = it.next();
                    if ((next instanceof IMConversation) && ((IMConversation) next).getConversationType() == ConversationType.CONSULT_CHAT.getValue() && (linkedHashSet = this.x) != null) {
                        linkedHashSet.remove(next);
                    }
                }
            }
        } else {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
        this.f10795t = 3;
        SharePackage sharePackage4 = this.u;
        if (sharePackage4 != null && (imExtra = (ShareWebContent.ImExtra) C0K4F.LIZIZ(ShareWebContent.ImExtra.class, sharePackage4.getExtras().getString("im_extra"))) != null && imExtra.forbidMultiSelect) {
            this.f10795t = 2;
        }
        ActivityStack.addAppBackGroundListener(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initViews() {
        ImTextTitleBar titleBar;
        Context context = getContext();
        if (context != null) {
            Drawable drawable = ContextCompat.getDrawable(context, R.drawable.im_index_icon_recent_untouched);
            Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            Drawable drawable2 = ContextCompat.getDrawable(context, R.drawable.im_index_icon_recent_touched);
            Intrinsics.checkNotNull(drawable2, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
            Bitmap bitmap2 = ((BitmapDrawable) drawable2).getBitmap();
            Drawable drawable3 = ContextCompat.getDrawable(context, R.drawable.im_relation_index_friend_untouched);
            Intrinsics.checkNotNull(drawable3, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
            Bitmap bitmap3 = ((BitmapDrawable) drawable3).getBitmap();
            Drawable drawable4 = ContextCompat.getDrawable(context, R.drawable.im_relation_index_friend);
            Intrinsics.checkNotNull(drawable4, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
            Bitmap bitmap4 = ((BitmapDrawable) drawable4).getBitmap();
            Paint paint = new Paint(1);
            Context context2 = getContext();
            if (context2 != null) {
                paint.setTextSize(UIUtils.dip2Px(context2, 11.0f));
                paint.setTextAlign(Paint.Align.CENTER);
                paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.TextPrimary));
            }
            C1105004Dt c1105004DtTV = TV();
            c1105004DtTV.LJ = MapsKt__MapsKt.mapOf(TuplesKt.to("recent", new C1105104Du(bitmap, bitmap2)), TuplesKt.to("Friend", new C1105104Du(bitmap3, bitmap4)));
            c1105004DtTV.LIZ(CollectionsKt__CollectionsKt.mutableListOf("recent", "Friend"));
        }
        super.initViews();
        C1854550yFe.LJJLIIIIJ(UV().f);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        this.C = new RelationSelectShareDelegate(activity, this.B, (ViewGroup) _$_findCachedViewById(R.id.n_f_res_0x7f0a5fab), (ViewGroup) _$_findCachedViewById(R.id.qpe), this.u, this.v, this.w, this.x, this.z, this.E, (MeasureLinearLayout) _$_findCachedViewById(R.id.pl3), this.G);
        if (!jW()) {
            View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d1915, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS73S0100000_36(this, 53));
            viewInflate.setBackground(C1030470coU.LIZ(getContext()));
            SharePackage sharePackage = this.u;
            if (sharePackage != null && CommonExtKt.LJJJIL(sharePackage)) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fw7)).setText(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114a7d));
            }
            addHeaderView(viewInflate);
        }
        String str = this.D;
        if (str != null && str.length() != 0 && (titleBar = getTitleBar()) != null) {
            titleBar.setHint(str);
        }
    }

    public final String kW() {
        List<Pair<Integer, Integer>> listHW;
        int size;
        int size2;
        List<IMContact> listSubList;
        List<IMContact> value = UV().g.getValue();
        if (value == null || (listHW = hW()) == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listHW, 10));
        for (Pair<Integer, Integer> pair : listHW) {
            if (pair.getFirst().intValue() >= 0 && pair.getSecond().intValue() <= value.size() && pair.getFirst().intValue() <= pair.getSecond().intValue()) {
                listSubList = value.subList(pair.getFirst().intValue(), pair.getSecond().intValue());
            } else {
                listSubList = null;
            }
            arrayList.add(listSubList);
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            List list = (List) it.next();
            if (list != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof IMConversation) {
                        arrayList3.add(obj);
                    }
                }
                size = arrayList3.size();
            } else {
                size = 0;
            }
            i += size;
            if (list != null) {
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : list) {
                    if (obj2 instanceof IMUser) {
                        arrayList4.add(obj2);
                    }
                }
                size2 = arrayList4.size();
            } else {
                size2 = 0;
            }
            arrayList2.add(Integer.valueOf(size2));
        }
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList2, "_", null, null, 0, null, null, 62, null));
        sb.append('_');
        sb.append(i);
        return sb.toString();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void updateTitleBar() {
        Context contextLIZJ;
        DmtTextView rightTexView;
        Context contextLIZJ2;
        DmtTextView rightTexView2;
        super.updateTitleBar();
        if (this.C != null) {
            ViewGroup rightView = ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).getRightView();
            if (rightView != null) {
                rightView.setVisibility(8);
            }
            ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).getRightTexView().setVisibility(8);
            return;
        }
        if (UV().rl1()) {
            if (UV().ql1() == 0) {
                ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).setRightText(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114952));
                ViewGroup rightView2 = ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).getRightView();
                if (rightView2 != null) {
                    rightView2.setEnabled(false);
                }
                ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).getRightTexView().getPaint().setFakeBoldText(false);
                ImTextTitleBar imTextTitleBar = (ImTextTitleBar) _$_findCachedViewById(R.id.title_bar);
                ImTextTitleBar titleBar = getTitleBar();
                if (titleBar == null || (rightTexView2 = titleBar.getRightTexView()) == null || (contextLIZJ2 = rightTexView2.getContext()) == null) {
                    contextLIZJ2 = C1740710vI2.LIZJ();
                }
                imTextTitleBar.setRightTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLIZJ2, R.color.__res_0x7f061183));
                return;
            }
            ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).setRightText(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114955, Integer.valueOf(UV().ql1())));
            ViewGroup rightView3 = ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).getRightView();
            if (rightView3 != null) {
                rightView3.setEnabled(true);
            }
            ((ImTextTitleBar) _$_findCachedViewById(R.id.title_bar)).getRightTexView().getPaint().setFakeBoldText(true);
            ImTextTitleBar imTextTitleBar2 = (ImTextTitleBar) _$_findCachedViewById(R.id.title_bar);
            ImTextTitleBar titleBar2 = getTitleBar();
            if (titleBar2 == null || (rightTexView = titleBar2.getRightTexView()) == null || (contextLIZJ = rightTexView.getContext()) == null) {
                contextLIZJ = C1740710vI2.LIZJ();
            }
            imTextTitleBar2.setRightTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLIZJ, R.color.__res_0x7f06175d));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final View _$_findCachedViewById(int i) {
        if (this.s == null) {
            this.s = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.s.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.s.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberSearched(List<? extends IMContact> list) {
        SharePackage sharePackage = this.u;
        if (sharePackage != null && sharePackage.getExtras().getBoolean("isShieldSelf") && list != null) {
            list = C1748700vUv.LJIIJJI(list);
        }
        super.onMemberSearched(list);
        RelationSelectShareDelegate relationSelectShareDelegate = this.C;
        if (relationSelectShareDelegate != null && list != null && !list.isEmpty() && 0 == 0 && relationSelectShareDelegate.q) {
            relationSelectShareDelegate.c.setVisibility(0);
            relationSelectShareDelegate.q = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final AbstractC397190Fb0 IV(FragmentActivity lifecycleOwner) throws IllegalAccessException {
        ViewModel viewModel;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ALambdaS920S0100000_36 aLambdaS920S0100000_36 = new ALambdaS920S0100000_36(this, 340);
        if (lifecycleOwner instanceof Fragment) {
            viewModel = ViewModelProviders.of((Fragment) lifecycleOwner, this.f10833m).get(RelationMemberListViewModel.class.getName(), (Class<ViewModel>) RelationMemberListViewModel.class);
            aLambdaS920S0100000_36.invoke(viewModel);
        } else if (lifecycleOwner instanceof FragmentActivity) {
            viewModel = ViewModelProviders.of(lifecycleOwner, this.f10833m).get(RelationMemberListViewModel.class.getName(), (Class<ViewModel>) RelationMemberListViewModel.class);
            aLambdaS920S0100000_36.invoke(viewModel);
        } else {
            throw new IllegalAccessException("owner must be either FragmentActivity or Fragment");
        }
        return (AbstractC397190Fb0) viewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, java.util.List] */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberLoaded(List<? extends IMContact> list) {
        String string;
        T tLJIIJ;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = list;
        SharePackage sharePackage = this.u;
        T tLJIIIZ = 0;
        if (sharePackage != null) {
            if (sharePackage.getExtras().getBoolean("isShieldSelf") && list != 0) {
                objectRef.element = C1748700vUv.LJIIJJI(list);
            }
            if (jW()) {
                List list2 = (List) objectRef.element;
                if (list2 != null) {
                    tLJIIJ = C1748700vUv.LJIIJ(list2);
                } else {
                    tLJIIJ = 0;
                }
                objectRef.element = tLJIIJ;
            }
            String string2 = sharePackage.getExtras().getString("aweType");
            if (string2 != null && Intrinsics.areEqual(string2, "2610")) {
                List list3 = (List) objectRef.element;
                if (list3 != null) {
                    tLJIIIZ = C1748700vUv.LJIIIZ(list3);
                }
                objectRef.element = tLJIIIZ;
            }
        }
        List<? extends IMContact> mutableList = (List) objectRef.element;
        if (mutableList != null && !mutableList.isEmpty() && (string = C1754050vdY.LJ().LIZ.getString("hotsoon_relation_notice", "")) != null && string.length() != 0) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) mutableList);
            mutableList.add(new HotSoonRelationNotice(string));
        }
        super.onMemberLoaded(mutableList);
        RelationSelectShareDelegate relationSelectShareDelegate = this.C;
        if (relationSelectShareDelegate != null && mutableList != null && !mutableList.isEmpty() && relationSelectShareDelegate.q) {
            relationSelectShareDelegate.c.setVisibility(0);
            relationSelectShareDelegate.q = true;
        }
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0xwW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.lW()) {
                        RelationMemberSelectFragment relationMemberSelectFragment = this.a;
                        if (!relationMemberSelectFragment.F) {
                            relationMemberSelectFragment.F = true;
                            relationMemberSelectFragment.mW("show");
                        }
                    }
                }
            });
        }
    }

    public final void mW(String str) {
        String string;
        String string2;
        List<IMContact> value;
        Pair<List<String>, List<Integer>> value2;
        LinearLayoutManager linearLayoutManager;
        int iIntValue;
        IMConversation iMConversation;
        String conversationId;
        Bundle extras;
        Bundle extras2;
        SharePackage sharePackage = this.u;
        String strJoinToString$default = "";
        if (sharePackage == null || (extras2 = sharePackage.getExtras()) == null || (string = Integer.valueOf(extras2.getInt("game_id")).toString()) == null) {
            string = "";
        }
        SharePackage sharePackage2 = this.u;
        if (sharePackage2 == null || (extras = sharePackage2.getExtras()) == null || (string2 = extras.getString("link_id", "")) == null) {
            string2 = "";
        }
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (Intrinsics.areEqual(str, "show") && (value = UV().g.getValue()) != null && (value2 = UV().j.getValue()) != null) {
            RecyclerView memberListView = getMemberListView();
            RecyclerView.LayoutManager layoutManager = null;
            if (memberListView != null) {
                layoutManager = memberListView.getLayoutManager();
            }
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                int iMax = Math.max(linearLayoutManager.findFirstVisibleItemPosition(), 0);
                int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                Integer num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) value2.getSecond());
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                int iMin = Math.min(iFindLastVisibleItemPosition, iIntValue);
                if (iMax >= 0 && iMax < iMin && iMin <= value.size()) {
                    List<IMContact> listSubList = value.subList(iMax, iMin);
                    ArrayList arrayList = new ArrayList();
                    for (IMContact iMContact : listSubList) {
                        if ((iMContact instanceof IMConversation) && (iMConversation = (IMConversation) iMContact) != null && (conversationId = iMConversation.getConversationId()) != null) {
                            arrayList.add(conversationId);
                        }
                    }
                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, "_", null, null, 0, null, null, 62, null);
                }
            }
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("to_group_id", strJoinToString$default);
        c1849320y7D.LJJIFFI("event_type", str);
        c1849320y7D.LJJIFFI("chat_type", "private");
        c1849320y7D.LJJIFFI("game_app_id", string);
        c1849320y7D.LJJIFFI("link_id", string2);
        c1849320y7D.LJJIFFI("params_for_special", "game_invite");
        c1849320y7D.LJJIFFI("friend_cnt", kW());
        C1866710yZG.LJFF("game_invite_list", c1849320y7D.builder());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void onMemberSelected(List<? extends IMContact> list) {
        C1844280xz5 c1844280xz5;
        String itemType;
        Long lValueOf;
        String str;
        String itemType2;
        RelationMemberListViewModel relationMemberListViewModelUV;
        SharePackage sharePackage;
        Map<String, String> extraLogParams;
        SharePackage sharePackage2;
        Map<String, String> mapEmptyMap;
        SharePackage sharePackage3;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!((List) this.A.getValue()).contains(next)) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                IMContact iMContact = (IMContact) it2.next();
                SharePackage sharePackage4 = this.u;
                if (sharePackage4 != null) {
                    if (this.w == null) {
                        str = "chat_list";
                    } else {
                        str = "chat_forward";
                    }
                    new C1854550yFe();
                    C1854550yFe.LLILZ(sharePackage4, iMContact, false, false, str);
                    try {
                        RelationMemberListViewModel relationMemberListViewModelUV2 = UV();
                        if (relationMemberListViewModelUV2 != null && (sharePackage3 = relationMemberListViewModelUV2.v) != null) {
                            itemType2 = sharePackage3.getItemType();
                        } else {
                            itemType2 = null;
                        }
                        if (Intrinsics.areEqual(itemType2, "web") && (relationMemberListViewModelUV = UV()) != null && (sharePackage = relationMemberListViewModelUV.v) != null && (extraLogParams = PlatformAbility.LIZIZ.getShare().getExtraLogParams(sharePackage)) != null && !extraLogParams.isEmpty() && (sharePackage2 = this.u) != null) {
                            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                            String extraMobEventMapForChannelClick = platformAbility.getShare().getExtraMobEventMapForChannelClick(sharePackage2);
                            if (extraMobEventMapForChannelClick != null && extraMobEventMapForChannelClick.length() > 0) {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                linkedHashMap.put("click_area", "friends");
                                SharePackage sharePackage5 = this.u;
                                if (sharePackage5 == null || (mapEmptyMap = platformAbility.getShare().getExtraLogParams(sharePackage5)) == null) {
                                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                                }
                                linkedHashMap.putAll(mapEmptyMap);
                                C1866710yZG.LJFF(extraMobEventMapForChannelClick, linkedHashMap);
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.rel41", "onemem1sel1", "java/lang/Exception", ProfileManager.VERSION);
                        C559630LqQ.LJI(e, false, false, 14);
                    }
                }
            }
            ((List) this.A.getValue()).clear();
            ((List) this.A.getValue()).addAll(list);
        }
        if (!UV().rl1()) {
            if (list != null) {
                for (IMContact iMContact2 : list) {
                    C1845760y1T.LJII(getContext(), Collections.singletonList(iMContact2), UV().v, UV().w, new Callback() { // from class: X.0xwS
                        @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                        public final void run(Object obj) {
                            FragmentActivity activity;
                            int i;
                            Boolean bool = (Boolean) obj;
                            C1842670xwU c1842670xwU = this.LIZ.B;
                            if (c1842670xwU != null) {
                                RelationPanelData relationPanelData = new RelationPanelData();
                                if (bool.booleanValue()) {
                                    i = 1;
                                } else {
                                    i = 2;
                                }
                                relationPanelData.setShareStatus(i);
                                c1842670xwU.run(relationPanelData);
                            }
                            this.LIZ.UV().f1555m.postValue(CollectionsKt__CollectionsKt.emptyList());
                            if (bool.booleanValue() && (activity = this.LIZ.getActivity()) != null) {
                                activity.finish();
                            }
                        }
                    });
                    BaseContent baseContent = UV().w;
                    if (baseContent != null) {
                        SharePackage sharePackageGenerateSharePackage = baseContent.generateSharePackage();
                        if (sharePackageGenerateSharePackage != null) {
                            itemType = sharePackageGenerateSharePackage.getItemType();
                        } else {
                            itemType = null;
                        }
                        String strLJIIJ = CommonExtKt.LJIIJ(itemType);
                        if (!TextUtils.isEmpty(strLJIIJ)) {
                            if (iMContact2 instanceof IMUser) {
                                IMUser iMUser = (IMUser) iMContact2;
                                String uid = iMUser.getUid();
                                if (uid != null) {
                                    lValueOf = Long.valueOf(Long.parseLong(uid));
                                } else {
                                    lValueOf = null;
                                }
                                String strLIZIZ = C1754620veT.LIZIZ(C0G0D.LJII(lValueOf));
                                new C1854550yFe();
                                C1854550yFe.LLIIIILZ(strLJIIJ, strLIZIZ, iMUser.getUid(), baseContent);
                            } else if (iMContact2 instanceof IMConversation) {
                                new C1854550yFe();
                                C1854550yFe.LLIIIILZ(strLJIIJ, ((IMConversation) iMContact2).getConversationId(), "", baseContent);
                            }
                        }
                    }
                }
            }
        } else {
            super.onMemberSelected(list);
        }
        final RelationSelectShareDelegate relationSelectShareDelegate = this.C;
        if (relationSelectShareDelegate != null) {
            LinkedHashSet<IMContact> linkedHashSet = new LinkedHashSet<>(list);
            relationSelectShareDelegate.p = linkedHashSet;
            if (!relationSelectShareDelegate.LJFF() && !relationSelectShareDelegate.LIZLLL() && (c1844280xz5 = relationSelectShareDelegate.o) != null) {
                c1844280xz5.LIZ(linkedHashSet);
            }
            relationSelectShareDelegate.LJIIIZ();
            if (!linkedHashSet.isEmpty() && relationSelectShareDelegate.c.getVisibility() != 0) {
                ViewGroup viewGroup = relationSelectShareDelegate.c;
                float f = RelationSelectShareDelegate.s;
                viewGroup.setTranslationY(f);
                relationSelectShareDelegate.c.setVisibility(0);
                relationSelectShareDelegate.q = true;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(relationSelectShareDelegate.c, "translationY", f, 0.0f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(relationSelectShareDelegate.c, "alpha", 0.4f, 1.0f);
                objectAnimatorOfFloat.setDuration(220L);
                objectAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.14f, 1.0f, 0.34f, 1.0f));
                objectAnimatorOfFloat2.setDuration(80L);
                objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0xwY
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        relationSelectShareDelegate.LJII(true);
                    }
                });
                animatorSet.start();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        Serializable serializableExtra;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        if (i == 224 && intent != null && (serializableExtra = intent.getSerializableExtra("key_selected_contact")) != null) {
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type java.util.LinkedHashSet<com.ss.android.ugc.aweme.im.service.model.IMContact>");
            HashSet hashSet = (HashSet) serializableExtra;
            UV().Fl1(CollectionsKt___CollectionsKt.toList(hashSet));
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                IMContact iMContact = (IMContact) it.next();
                SharePackage sharePackage = UV().v;
                if (sharePackage != null) {
                    C1084600eDn.LIZ(iMContact, sharePackage, "share_more");
                }
            }
        }
        SceneContextTracker.pop(zPush);
    }
}

package com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager;

import X.C1754710vec;
import X.C1862450ySO;
import X.C1863970yUq;
import X.InterfaceC1728110uxi;
import Y.AObserverS266S0100000_36;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessageTabEventObservableApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ChatSocialIn5KTabListUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ServiceTabListUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListState;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.subtabs.AllTabListUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.subtabs.GetInfoLabelTabListUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.subtabs.HighIntentionLabelTabListUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.subtabs.UnreadTabListUI;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes31.dex */
public class HalfPageMultiTabPagerUI extends BasicMultiTabPagerUI {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty messageTabChangeObservableApi$delegate;
    public final ReadOnlyProperty messageTabClickObservableApi$delegate;

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.BasicMultiTabPagerUI, com.ss.android.ugc.aweme.rips.RipsViewPagerUI, com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final MessageTabEventObservableApi getMessageTabChangeObservableApi() {
        return (MessageTabEventObservableApi) this.messageTabChangeObservableApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final MessageTabEventObservableApi getMessageTabClickObservableApi() {
        return (MessageTabEventObservableApi) this.messageTabClickObservableApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(HalfPageMultiTabPagerUI.class, "messageTabClickObservableApi", "getMessageTabClickObservableApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/MessageTabEventObservableApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(HalfPageMultiTabPagerUI.class, "messageTabChangeObservableApi", "getMessageTabChangeObservableApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/MessageTabEventObservableApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    private final List<C1863970yUq> attachTabPageUnderFineKFans() {
        IMLog.LJII("createFragment in social tab");
        ArrayList arrayList = new ArrayList();
        SessionListUI sessionListUI = new SessionListUI(getRipsContext(), null);
        bindInternal(sessionListUI, SessionListUI.class, BaseSessionListLogic.class, SessionListState.class, true);
        arrayList.add(new C1863970yUq(sessionListUI, 100));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.BasicMultiTabPagerUI
    public List<C1863970yUq> attachTabPages() {
        if (EnterpriseModeManager.LIZJ()) {
            return attachTabPageInEnterpriseMode();
        }
        IPrivateConfig.LIZ.getClass();
        if (C1754710vec.LIZ(C1754710vec.LIZIZ)) {
            return attachTabPageOverFineKFans();
        }
        return attachTabPageUnderFineKFans();
    }

    private final List<C1863970yUq> attachTabPageOverFineKFans() {
        IMLog.LJII("createFragment in 5k");
        ChatSocialIn5KTabListUI chatSocialIn5KTabListUI = new ChatSocialIn5KTabListUI(getRipsContext());
        bindInternal(chatSocialIn5KTabListUI, ChatSocialIn5KTabListUI.class, BaseSessionListLogic.class, SessionListState.class, true);
        ServiceTabListUI serviceTabListUI = new ServiceTabListUI(getRipsContext());
        bindInternal(serviceTabListUI, ServiceTabListUI.class, BaseSessionListLogic.class, SessionListState.class, true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1863970yUq(chatSocialIn5KTabListUI, 103));
        arrayList.add(new C1863970yUq(serviceTabListUI, 105));
        return arrayList;
    }

    public final List<C1863970yUq> attachTabPageInEnterpriseMode() {
        ArrayList arrayList = new ArrayList();
        AllTabListUI allTabListUI = new AllTabListUI(getRipsContext());
        bindInternal(allTabListUI, AllTabListUI.class, BaseSessionListLogic.class, SessionListState.class, true);
        arrayList.add(new C1863970yUq(allTabListUI, 113));
        UnreadTabListUI unreadTabListUI = new UnreadTabListUI(getRipsContext());
        bindInternal(unreadTabListUI, UnreadTabListUI.class, BaseSessionListLogic.class, SessionListState.class, true);
        arrayList.add(new C1863970yUq(unreadTabListUI, 112));
        HighIntentionLabelTabListUI highIntentionLabelTabListUI = new HighIntentionLabelTabListUI(getRipsContext());
        bindInternal(highIntentionLabelTabListUI, HighIntentionLabelTabListUI.class, BaseSessionListLogic.class, SessionListState.class, true);
        arrayList.add(new C1863970yUq(highIntentionLabelTabListUI, 110));
        GetInfoLabelTabListUI getInfoLabelTabListUI = new GetInfoLabelTabListUI(getRipsContext());
        bindInternal(getInfoLabelTabListUI, GetInfoLabelTabListUI.class, BaseSessionListLogic.class, SessionListState.class, true);
        arrayList.add(new C1863970yUq(getInfoLabelTabListUI, 111));
        return arrayList;
    }

    public final Integer tryToChangeTab(String str) {
        if (Intrinsics.areEqual(ProfileManager.VERSION, str)) {
            return Integer.valueOf(changeToPagTag(112));
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HalfPageMultiTabPagerUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.messageTabClickObservableApi$delegate = getInjectionAware().LJI(this, MessageTabEventObservableApi.class, null);
        this.messageTabChangeObservableApi$delegate = getInjectionAware().LJI(this, MessageTabEventObservableApi.class, null);
    }

    public final int changeToPagTag(int i) {
        int currentItem = getViewPager().getCurrentItem();
        List<C1863970yUq> pages = getPages();
        if (pages != null) {
            int i2 = 0;
            for (Object obj : pages) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (((C1863970yUq) obj).LIZIZ == i) {
                    currentItem = i2;
                }
                i2 = i3;
            }
        }
        if (currentItem != getViewPager().getCurrentItem()) {
            getViewPager().setCurrentItem(currentItem, false);
        }
        return currentItem;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.BasicMultiTabPagerUI, com.ss.android.ugc.aweme.rips.RipsViewPagerUI, com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        LiveData<Object> onMessageTabChange;
        LiveData<Object> onMessageTabClick;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        IPrivateConfig.LIZ.getClass();
        if (C1754710vec.LIZ(C1754710vec.LIZIZ)) {
            getViewPager().setOffscreenPageLimit(3);
        }
        MessageTabEventObservableApi messageTabClickObservableApi = getMessageTabClickObservableApi();
        if (messageTabClickObservableApi != null && (onMessageTabClick = messageTabClickObservableApi.getOnMessageTabClick()) != null) {
            onMessageTabClick.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObserverS266S0100000_36(this, 8));
        }
        if (!TextUtils.isEmpty(C1862450ySO.LIZ)) {
            C1862450ySO.LIZIZ = tryToChangeTab(C1862450ySO.LIZ);
        }
        MessageTabEventObservableApi messageTabChangeObservableApi = getMessageTabChangeObservableApi();
        if (messageTabChangeObservableApi != null && (onMessageTabChange = messageTabChangeObservableApi.getOnMessageTabChange()) != null) {
            onMessageTabChange.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObserverS266S0100000_36(this, 9));
        }
    }
}

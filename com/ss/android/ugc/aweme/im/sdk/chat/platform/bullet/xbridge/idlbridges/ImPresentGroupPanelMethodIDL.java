package com.ss.android.ugc.aweme.im.sdk.chat.platform.bullet.xbridge.idlbridges;

import X.AbstractC1838200xpH;
import X.AbstractC1839350xr8;
import X.C1070370dqq;
import X.C1434005cd;
import X.C1434105ce;
import X.C1838210xpI;
import X.C1838240xpL;
import X.C1838840xqJ;
import X.C1839000xqZ;
import X.C1839420xrF;
import X.C1839430xrG;
import X.C1839590xrW;
import X.C1840390xso;
import X.C553401yz;
import X.InterfaceC1838920xqR;
import X.InterfaceC1839360xr9;
import X.InterfaceC1839370xrA;
import X.InterfaceC383400Etr;
import Y.AConsumerS96S0100000_8;
import Y.AOSubscribeS81S1100000_8;
import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.newshareconfig.BaseShareConfigRepo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.root.group.creategroup.CreateNewGroupInputBottomSheetDialog;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragment;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.PanelEvent;
import com.ss.android.ugc.aweme.im.service.model.SearchParams;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS973S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public final class ImPresentGroupPanelMethodIDL extends AbstractC1839350xr8 {
    public CompletionBlock<InterfaceC1839370xrA> d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class JsbGroupChatPanelType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ JsbGroupChatPanelType[] $VALUES;
        public static final JsbGroupChatPanelType NormalGroupCreatePanel;
        public static final JsbGroupChatPanelType PasswordGroupCreatePanel;
        public static final JsbGroupChatPanelType SelectMemberAndCreateGroup;
        public final String type;

        public static EnumEntries<JsbGroupChatPanelType> getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }

        public static JsbGroupChatPanelType[] values() {
            return (JsbGroupChatPanelType[]) $VALUES.clone();
        }

        static {
            JsbGroupChatPanelType jsbGroupChatPanelType = new JsbGroupChatPanelType("SelectMemberAndCreateGroup", 0, "0");
            SelectMemberAndCreateGroup = jsbGroupChatPanelType;
            JsbGroupChatPanelType jsbGroupChatPanelType2 = new JsbGroupChatPanelType("NormalGroupCreatePanel", 1, ProfileManager.VERSION);
            NormalGroupCreatePanel = jsbGroupChatPanelType2;
            JsbGroupChatPanelType jsbGroupChatPanelType3 = new JsbGroupChatPanelType("PasswordGroupCreatePanel", 2, "2");
            PasswordGroupCreatePanel = jsbGroupChatPanelType3;
            JsbGroupChatPanelType[] jsbGroupChatPanelTypeArr = {jsbGroupChatPanelType, jsbGroupChatPanelType2, jsbGroupChatPanelType3};
            $VALUES = jsbGroupChatPanelTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(jsbGroupChatPanelTypeArr);
        }

        public static JsbGroupChatPanelType valueOf(String str) {
            return (JsbGroupChatPanelType) Enum.valueOf(JsbGroupChatPanelType.class, str);
        }

        public JsbGroupChatPanelType(String str, int i, String str2) {
            this.type = str2;
        }
    }

    public final void LIZ(AbstractC1838200xpH abstractC1838200xpH) {
        if (abstractC1838200xpH instanceof C1070370dqq) {
            CompletionBlock<InterfaceC1839370xrA> completionBlock = this.d;
            if (completionBlock != null) {
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1839370xrA.class);
                InterfaceC1839370xrA interfaceC1839370xrA = (InterfaceC1839370xrA) xBaseModelCreateXModel;
                interfaceC1839370xrA.setStatus(0);
                C1070370dqq c1070370dqq = (C1070370dqq) abstractC1838200xpH;
                interfaceC1839370xrA.setConversationId(c1070370dqq.LIZJ);
                interfaceC1839370xrA.setConversationName(c1070370dqq.LJ);
                XBaseResultModel xBaseResultModel = (XBaseResultModel) xBaseModelCreateXModel;
                String strLIZ = abstractC1838200xpH.LIZ();
                if (strLIZ == null) {
                    strLIZ = "";
                }
                completionBlock.onSuccess(xBaseResultModel, strLIZ);
            }
            C553401yz.LIZ(0, "imPresentGroupPanel", 0L, null, null, null);
        } else if (abstractC1838200xpH instanceof C1434005cd) {
            CompletionBlock<InterfaceC1839370xrA> completionBlock2 = this.d;
            if (completionBlock2 != null) {
                XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1839370xrA.class);
                ((InterfaceC1839370xrA) xBaseModelCreateXModel2).setStatus(1);
                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
            }
            C553401yz.LIZ(0, "imPresentGroupPanel", 0L, null, abstractC1838200xpH.LIZ(), null);
        } else if (abstractC1838200xpH instanceof C1838210xpI) {
            CompletionBlock<InterfaceC1839370xrA> completionBlock3 = this.d;
            if (completionBlock3 != null) {
                String strLIZ2 = abstractC1838200xpH.LIZ();
                if (strLIZ2 == null) {
                    strLIZ2 = "建群失败";
                }
                XBaseModel xBaseModelCreateXModel3 = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1839370xrA.class);
                ((InterfaceC1839370xrA) xBaseModelCreateXModel3).setStatus(2);
                completionBlock3.onFailure(0, strLIZ2, (XBaseResultModel) xBaseModelCreateXModel3);
            }
            C553401yz.LIZ(1, "imPresentGroupPanel", 0L, null, abstractC1838200xpH.LIZ(), null);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        this.d = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v12, types: [X.0xpP] */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        final FragmentActivity fragmentActivity;
        ?? EmptyList;
        String string;
        List listSplit$default;
        String string2;
        String string3;
        InterfaceC1839360xr9 params = (InterfaceC1839360xr9) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.d = callback;
        Map<String, Object> bizExtension = params.getBizExtension();
        HashMap<String, String> map = new HashMap<>();
        for (Map.Entry<String, Object> entry : params.getTrackDict().entrySet()) {
            map.put(entry.getKey(), entry.getValue().toString());
        }
        String str = map.get("enter_from");
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = map.get("enter_method");
        if (str3 != null) {
            str2 = str3;
        }
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) ownerActivity;
        } else {
            fragmentActivity = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(bizExtension.get("need_transfer_to_group"), ProfileManager.VERSION);
        ?? LIZ = C1838240xpL.LIZ(CreateGroupParams.Companion);
        LIZ.LIZ = params.getCreateSource();
        String groupChatPanelType = params.getGroupChatPanelType();
        if (Intrinsics.areEqual(groupChatPanelType, JsbGroupChatPanelType.SelectMemberAndCreateGroup.getType())) {
            if (fragmentActivity != null) {
                RelationFilterParams relationFilterParams = new RelationFilterParams(0, false);
                relationFilterParams.LJI = true;
                relationFilterParams.LJIIIIZZ = false;
                relationFilterParams.LJIIIZ = false;
                relationFilterParams.LJIIL = false;
                relationFilterParams.LJIILLIIL = false;
                String string4 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                ContactParams.Builder builder = new ContactParams.Builder();
                SearchParams.Builder builder2 = new SearchParams.Builder();
                builder2.LJ = fragmentActivity.getResources().getString(R.string.__res_0x7f113c6e);
                builder2.LIZIZ = new InterfaceC383400Etr<IMContact>() { // from class: X.0Ero
                    public Disposable LIZ;

                    @Override // X.InterfaceC383400Etr
                    public final void LIZ(final String keyword, final Function3 searchCallback, List data) {
                        Intrinsics.checkNotNullParameter(keyword, "keyword");
                        Intrinsics.checkNotNullParameter(data, "data");
                        Intrinsics.checkNotNullParameter(searchCallback, "searchCallback");
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : data) {
                            if (obj instanceof IMUser) {
                                arrayList.add(obj);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            IMContact iMContact = (IMContact) it.next();
                            Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                            arrayList2.add(iMContact);
                        }
                        this.LIZ = Observable.create(new AOSubscribeS81S1100000_8(arrayList2, keyword, 1)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS96S0100000_8(new Function1<List<IMUser>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.platform.bullet.xbridge.idlbridges.ImPresentGroupPanelMethodIDL$handle$1$enterRelationParams$1$doSearch$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(List<IMUser> list) {
                                searchCallback.invoke(keyword, list, null);
                                return Unit.INSTANCE;
                            }
                        }, 14), new AConsumerS96S0100000_8(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.platform.bullet.xbridge.idlbridges.ImPresentGroupPanelMethodIDL$handle$1$enterRelationParams$1$doSearch$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                searchCallback.invoke(keyword, null, th);
                                return Unit.INSTANCE;
                            }
                        }, 14));
                    }
                };
                builder.LIZ.LJI = builder2.build();
                ListParams.Builder builder3 = new ListParams.Builder();
                builder3.chooseMode(C1839590xrW.LIZIZ);
                builder3.cellInterceptor(new ICellInterceptorPanelEventListener() { // from class: X.0xm9
                    @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                    public final void LIZJ(boolean z) {
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener, com.ss.android.ugc.aweme.im.service.model.IPanelEventListener
                    public void onPanelEvent(PanelEvent panelEvent) {
                        ICellInterceptorPanelEventListener.DefaultImpls.onPanelEvent(this, panelEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                    public final void onShow(BottomSheetDialog bottomSheetDialog) {
                        ICellInterceptorPanelEventListener.DefaultImpls.onShow(this, bottomSheetDialog);
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                    public final void LIZ(DmtStatusView statusView) {
                        Intrinsics.checkNotNullParameter(statusView, "statusView");
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                    public final void LJ(PanelEvent panelEvent) {
                        Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
                    }

                    @Override // com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener
                    public final boolean LIZLLL(View view, PanelEvent panelEventBeforeInterceptor, BottomSheetDialog bottomSheetDialog, InterfaceC1838970xqW interfaceC1838970xqW) {
                        List<IMContact> list;
                        Intrinsics.checkNotNullParameter(panelEventBeforeInterceptor, "panelEventBeforeInterceptor");
                        if (Intrinsics.areEqual(panelEventBeforeInterceptor.LJ, Boolean.TRUE) || (list = panelEventBeforeInterceptor.LJFF) == null || list.size() < 10) {
                            return false;
                        }
                        DuxToast.showText(fragmentActivity, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114926, 10));
                        return true;
                    }
                });
                builder3.contactListConfig(BaseShareConfigRepo.LIZ(relationFilterParams, null, null));
                builder.LIZIZ(builder3.build());
                C1839420xrF c1839420xrF = new C1839420xrF();
                LIZ.LJ = string4;
                LIZ.LJI = map;
                c1839420xrF.LIZIZ(LIZ.LIZ(), new ALambdaS973S0100000_36(this, 19));
                ChatEnterParams chatEnterParams = new ChatEnterParams();
                chatEnterParams.setEnterChatWithFloatMode(true);
                c1839420xrF.LJIIJ = zAreEqual;
                c1839420xrF.LJIIJJI = chatEnterParams;
                C1839430xrG mainBtnParams = c1839420xrF.LIZ();
                Intrinsics.checkNotNullParameter(mainBtnParams, "mainBtnParams");
                builder.LIZ.LJIILL = mainBtnParams;
                builder.LIZ.LJIIJJI = map;
                ContactParams contactParamsBuild = builder.build();
                int i = ContactSelectFragment.L1;
                C1840390xso.LIZ(fragmentActivity, contactParamsBuild);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(groupChatPanelType, JsbGroupChatPanelType.NormalGroupCreatePanel.getType())) {
            Object obj = bizExtension.get("default_conversation_name");
            if (obj != null) {
                obj.toString();
            }
            Object obj2 = bizExtension.get("placeholder_name");
            if (obj2 != null) {
                string2 = obj2.toString();
            } else {
                string2 = null;
            }
            Object obj3 = bizExtension.get("confirm_button_name");
            if (obj3 != null) {
                string3 = obj3.toString();
            } else {
                string3 = null;
            }
            if (fragmentActivity != null) {
                C1434105ce c1434105ce = CreateNewGroupInputBottomSheetDialog.Companion;
                ImPresentGroupPanelMethodIDL$handle$2$1 imPresentGroupPanelMethodIDL$handle$2$1 = new ImPresentGroupPanelMethodIDL$handle$2$1(this);
                c1434105ce.getClass();
                C1434105ce.LIZ(fragmentActivity, str, str2, string2, string3, null, "13", zAreEqual, map, imPresentGroupPanelMethodIDL$handle$2$1);
                return;
            }
            C553401yz.LIZ(1, "imPresentGroupPanel", 0L, String.valueOf(params.toJSON()), "activity 不是FragmentActivity", null);
            callback.onFailure(2, "activity 不是FragmentActivity", null);
            return;
        }
        if (!Intrinsics.areEqual(groupChatPanelType, JsbGroupChatPanelType.PasswordGroupCreatePanel.getType())) {
            return;
        }
        String string5 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
        InterfaceC1838920xqR interfaceC1838920xqRLJI = C1838840xqJ.LIZIZ.LJI();
        if (fragmentActivity == null) {
            return;
        }
        C1839000xqZ c1839000xqZ = new C1839000xqZ(5, string5);
        Boolean bool = Boolean.TRUE;
        LIZ.LJ = string5;
        Object obj4 = bizExtension.get("uid_list");
        if (obj4 != null && (string = obj4.toString()) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
            EmptyList = new ArrayList();
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull((String) it.next());
                if (longOrNull != null && longOrNull.longValue() != 0) {
                    EmptyList.add(longOrNull);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        LIZ.LIZJ(EmptyList);
        c1839000xqZ.LIZIZ(bool, LIZ.LIZ(), new ALambdaS973S0100000_36(this, 20));
        Boolean boolValueOf = Boolean.valueOf(zAreEqual);
        ChatEnterParams chatEnterParams2 = new ChatEnterParams();
        chatEnterParams2.setEnterChatWithFloatMode(true);
        c1839000xqZ.LIZJ(boolValueOf, chatEnterParams2);
        c1839000xqZ.LJIIL = map;
        interfaceC1838920xqRLJI.LJI(fragmentActivity, c1839000xqZ.LIZ(), null, null);
    }
}

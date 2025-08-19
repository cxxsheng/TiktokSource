package com.ss.android.ugc.aweme.im.sdk.searchshare;

import X.C0G0D;
import X.C1376980lpN;
import X.C1740710vI2;
import X.C1754310vdy;
import X.C1835810xlQ;
import X.C1840650xtE;
import X.C1842280xvr;
import X.C1842380xw1;
import X.C1842500xwD;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.im.core.model.Conversation;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.utils.CreateGroupHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel;
import com.ss.android.ugc.aweme.im.service.SelectGroupChatStatus;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public final class HuolongguoCreateGroupMemberFragment extends CreateGroupAndShareSelectV1Fragment {
    public final Lazy H0 = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(675));

    /* renamed from: Y, reason: collision with root package name */
    public List<String> f10853Y;
    public String Z;

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectV1Fragment, com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final int getLayoutResId() {
        return R.layout.__res_0x7f0d1807;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectV1Fragment, com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/searchshare/HuolongguoCreateGroupMemberFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectV1Fragment, com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "HuolongguoCreateGroupMemberFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment
    public final int lW() {
        return C1840650xtE.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment
    public final int mW() {
        return ((Number) this.H0.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void initParams() {
        String str;
        ArrayList<String> arrayList;
        super.initParams();
        EnterRelationParams enterRelationParams = this.k;
        List<String> mutableList = null;
        if (enterRelationParams != null) {
            str = enterRelationParams.A;
        } else {
            str = null;
        }
        this.Z = str;
        if (enterRelationParams != null && (arrayList = enterRelationParams.g2) != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        }
        this.f10853Y = mutableList;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectV1Fragment, com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        Callback<C1842280xvr> callback;
        super.onDestroy();
        EnterRelationParams enterRelationParams = this.k;
        if (enterRelationParams != null && (callback = enterRelationParams.V) != null) {
            C1842280xvr c1842280xvr = new C1842280xvr();
            c1842280xvr.LIZ = SelectGroupChatStatus.CANCEL.getValue();
            callback.run(c1842280xvr);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectV1Fragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final View createEmptyView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d18f2, null);
        uW(viewInflate);
        tW(viewInflate);
        sW(viewInflate);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.xcf);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        ViewGroup viewGroup = this.A;
        if (viewGroup != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.w9__res_0x7f0a97d6)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment
    public final void nW() {
        LifecycleOwner lifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        List<String> list = this.f10853Y;
        if (list != null && !list.isEmpty()) {
            UV().V0 = true;
            Context context = getContext();
            if (context == null || (lifecycleOwner = ContextExtKt.getLifecycleOwner(context)) == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new HuolongguoCreateGroupMemberFragment$handleInjectHeadInsertMember$1$1(this, null), 2, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00aa  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00aa -> B:40:0x009a). Please report as a decompilation issue!!! */
    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectV1Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void vW() throws android.content.res.Resources.NotFoundException {
        /*
            r10 = this;
            android.widget.TextView r8 = r10.E
            if (r8 != 0) goto L5
            return
        L5:
            android.content.Context r0 = r10.getContext()
            if (r0 != 0) goto Lc
            return
        Lc:
            X.0Fb0 r0 = r10.UV()
            int r7 = r0.ql1()
            int r0 = r10.mW()
            r6 = 0
            r5 = 1
            if (r7 < r0) goto L39
            r0 = 2131245191(0x7f083887, float:1.8106851E38)
            r8.setBackgroundResource(r0)
            android.content.Context r1 = r10.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r0 = 2131099796(0x7f060094, float:1.7811955E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            r8.setTextColor(r0)
        L33:
            r9 = 2131838078(0x7f11447e, float:1.930937E38)
            if (r7 <= 0) goto L6d
            goto L51
        L39:
            r0 = 2131245190(0x7f083886, float:1.810685E38)
            r8.setBackgroundResource(r0)
            android.content.Context r1 = r10.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r0 = 2131100039(0x7f060187, float:1.7812448E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            r8.setTextColor(r0)
            goto L33
        L51:
            android.content.Context r0 = r10.getContext()     // Catch: java.lang.Throwable -> L7e
            if (r0 == 0) goto Laa
            android.content.res.Resources r2 = r0.getResources()     // Catch: java.lang.Throwable -> L7e
            if (r2 == 0) goto Laa
            java.lang.Object[] r1 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L7e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L7e
            r1[r6] = r0     // Catch: java.lang.Throwable -> L7e
            r0 = 2131836012(0x7f113c6c, float:1.9305179E38)
            java.lang.String r0 = r2.getString(r0, r1)     // Catch: java.lang.Throwable -> L7e
            goto L9a
        L6d:
            android.content.Context r0 = r10.getContext()     // Catch: java.lang.Throwable -> L7e
            if (r0 == 0) goto Laa
            android.content.res.Resources r0 = r0.getResources()     // Catch: java.lang.Throwable -> L7e
            if (r0 == 0) goto Laa
            java.lang.String r0 = r0.getString(r9)     // Catch: java.lang.Throwable -> L7e
            goto L9a
        L7e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.sd.sea7.huo5"
            java.lang.String r2 = "gcgrbtte"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            android.content.Context r0 = r10.getContext()
            if (r0 == 0) goto Laa
            android.content.res.Resources r0 = r0.getResources()
            if (r0 == 0) goto Laa
            java.lang.String r0 = r0.getString(r9)
        L9a:
            r8.setText(r0)
            int r0 = r10.mW()
            if (r0 <= 0) goto Lac
            if (r7 <= 0) goto La6
            r6 = 1
        La6:
            r8.setEnabled(r6)
            return
        Laa:
            r0 = 0
            goto L9a
        Lac:
            r8.setEnabled(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.searchshare.HuolongguoCreateGroupMemberFragment.vW():void");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectV1Fragment, com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment
    public final void dW() {
        final ArrayList arrayList;
        Long lValueOf;
        String str;
        String str2;
        String str3;
        CreateGroupParams createGroupParams;
        Map<String, String> extParams;
        CreateGroupParams createGroupParams2;
        Map<String, String> extParams2;
        String uid;
        if (UV().ql1() >= mW()) {
            this.Q = true;
            C1376980lpN.LIZIZ();
            List<IMContact> value = UV().f1555m.getValue();
            if (value != null) {
                arrayList = new ArrayList();
                for (Object obj : value) {
                    if (obj instanceof IMUser) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = new ArrayList();
            }
            CreateGroupHelper createGroupHelper = C1754310vdy.LIZ;
            final CreateGroupParams createGroupParams3 = new CreateGroupParams();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (true) {
                lValueOf = null;
                if (!it.hasNext()) {
                    break;
                }
                IMUser iMUser = (IMUser) it.next();
                if ((iMUser instanceof IMUser) && iMUser != null && (uid = iMUser.getUid()) != null) {
                    lValueOf = StringsKt__StringNumberConversionsKt.toLongOrNull(uid);
                }
                arrayList2.add(Long.valueOf(C0G0D.LJII(lValueOf)));
            }
            createGroupParams3.addUserIdList(arrayList2);
            createGroupParams3.setFrom("HuolongguoCreateGroupMemberFragment");
            Pair[] pairArr = new Pair[5];
            EnterRelationParams enterRelationParams = this.k;
            if (enterRelationParams != null) {
                str = enterRelationParams.F;
            } else {
                str = null;
            }
            pairArr[0] = TuplesKt.to("enter_from", str);
            EnterRelationParams enterRelationParams2 = this.k;
            if (enterRelationParams2 != null) {
                str2 = enterRelationParams2.E;
            } else {
                str2 = null;
            }
            pairArr[1] = TuplesKt.to("enter_method", str2);
            pairArr[2] = TuplesKt.to("call_from", "HuolongguoCreateGroupMemberFragment");
            pairArr[3] = TuplesKt.to("qos_type", "create_group_panel");
            pairArr[4] = TuplesKt.to(UserBox.TYPE, this.F);
            createGroupParams3.setMobTechnicalExt(MapsKt__MapsKt.mapOf(pairArr));
            EnterRelationParams enterRelationParams3 = this.k;
            if (enterRelationParams3 != null && (createGroupParams2 = enterRelationParams3.j) != null && (extParams2 = createGroupParams2.getExtParams()) != null) {
                str3 = extParams2.get("create_source");
            } else {
                str3 = null;
            }
            createGroupParams3.setCreateSource(str3);
            EnterRelationParams enterRelationParams4 = this.k;
            if (enterRelationParams4 != null && (createGroupParams = enterRelationParams4.j) != null && (extParams = createGroupParams.getExtParams()) != null) {
                createGroupParams3.getExtParams().putAll(extParams);
            }
            createGroupParams3.setShowGroupPasswordCard(true);
            EnterRelationParams enterRelationParams5 = this.k;
            if (enterRelationParams5 != null) {
                lValueOf = Long.valueOf(enterRelationParams5.M);
            }
            final HashMap map = new HashMap();
            if (this.p == 51) {
                map.put("pitaya_create_group_type", "create_from_im_panel");
            } else {
                map.put("pitaya_create_group_type", "real_relation");
            }
            if (lValueOf != null && lValueOf.longValue() != -1) {
                map.put("chat_game_type", C1842380xw1.LIZ(lValueOf));
                map.put("task_type", lValueOf.toString());
            }
            createGroupParams3.setCallbackForInner(new Function2<Conversation, C1835810xlQ, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.searchshare.HuolongguoCreateGroupMemberFragment$createGroup$1$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:34:0x00a0 A[Catch: Exception -> 0x00e7, TryCatch #0 {Exception -> 0x00e7, blocks: (B:32:0x0093, B:34:0x00a0, B:36:0x00a6, B:37:0x00aa, B:39:0x00b0, B:40:0x00bd, B:42:0x00c2, B:44:0x00c8, B:45:0x00cc, B:47:0x00d1, B:49:0x00d7, B:50:0x00db, B:31:0x0091), top: B:81:0x0091 }] */
                /* JADX WARN: Removed duplicated region for block: B:47:0x00d1 A[Catch: Exception -> 0x00e7, TryCatch #0 {Exception -> 0x00e7, blocks: (B:32:0x0093, B:34:0x00a0, B:36:0x00a6, B:37:0x00aa, B:39:0x00b0, B:40:0x00bd, B:42:0x00c2, B:44:0x00c8, B:45:0x00cc, B:47:0x00d1, B:49:0x00d7, B:50:0x00db, B:31:0x0091), top: B:81:0x0091 }] */
                /* JADX WARN: Removed duplicated region for block: B:57:0x00f5  */
                /* JADX WARN: Removed duplicated region for block: B:60:0x0100  */
                /* JADX WARN: Removed duplicated region for block: B:63:0x010c  */
                /* JADX WARN: Removed duplicated region for block: B:66:0x012e  */
                /* JADX WARN: Removed duplicated region for block: B:74:0x0207  */
                /* JADX WARN: Removed duplicated region for block: B:76:0x0217  */
                /* JADX WARN: Removed duplicated region for block: B:79:0x021d  */
                /* JADX WARN: Removed duplicated region for block: B:80:0x025c  */
                /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
                /* JADX WARN: Type inference failed for: r8v7, types: [int] */
                @Override // kotlin.jvm.functions.Function2
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.im.core.model.Conversation r87, X.C1835810xlQ r88) {
                    /*
                        Method dump skipped, instructions count: 608
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.searchshare.HuolongguoCreateGroupMemberFragment$createGroup$1$3.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                }
            });
            createGroupHelper.getClass();
            CreateGroupHelper.LIZ(createGroupParams3);
            return;
        }
        Context context = getContext();
        if (context == null && (context = ActivityStack.getTopActivity()) == null) {
            context = C1740710vI2.LIZJ();
            Intrinsics.checkNotNullExpressionValue(context, "app(...)");
        }
        Context context2 = getContext();
        if (context2 == null && (context2 = ActivityStack.getTopActivity()) == null) {
            context2 = C1740710vI2.LIZJ();
            Intrinsics.checkNotNullExpressionValue(context2, "app(...)");
        }
        DuxToast.showText(context, context2.getString(R.string.__res_0x7f113dc5, Integer.valueOf(mW())));
    }

    @Subscribe(sticky = false, threadMode = ThreadMode.MAIN)
    public final void onEvent(C1842500xwD event) {
        Intrinsics.checkNotNullParameter(event, "event");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment
    /* renamed from: jW */
    public final RelationMemberListViewModel IV(LifecycleOwner lifecycleOwner) throws IllegalAccessException {
        ViewModel viewModel;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8(this, 291);
        if (lifecycleOwner instanceof Fragment) {
            viewModel = ViewModelProviders.of((Fragment) lifecycleOwner, this.f10833m).get(RelationMemberListViewModel.class.getName(), (Class<ViewModel>) RelationMemberListViewModel.class);
            aLambdaS892S0100000_8.invoke(viewModel);
        } else if (lifecycleOwner instanceof FragmentActivity) {
            viewModel = ViewModelProviders.of((FragmentActivity) lifecycleOwner, this.f10833m).get(RelationMemberListViewModel.class.getName(), (Class<ViewModel>) RelationMemberListViewModel.class);
            aLambdaS892S0100000_8.invoke(viewModel);
        } else {
            throw new IllegalAccessException("owner must be either FragmentActivity or Fragment");
        }
        return (RelationMemberListViewModel) viewModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01c4  */
    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectV1Fragment, com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment, com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r13, android.os.Bundle r14) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.searchshare.HuolongguoCreateGroupMemberFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }
}

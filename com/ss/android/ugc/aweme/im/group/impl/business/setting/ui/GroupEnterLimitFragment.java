package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.AbstractC1866010yY8;
import X.C0XKR;
import X.C1740710vI2;
import X.C1754620veT;
import X.C1830460xcn;
import X.C1832910xgk;
import X.C1832920xgl;
import X.C1832960xgp;
import X.C1833040xgx;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C397450FbQ;
import X.C522410KUa;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS157S0100000_19;
import Y.AObjectS326S0100000_36;
import Y.AObjectS515S0100000_36;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.group.impl.business.join.config.settings.GroupEntryLimitPageConfig;
import com.ss.android.ugc.aweme.im.group.impl.business.join.config.settings.IMGroupReviewSetting;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupEnterLimitFragment;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.util.GroupEntryLimitHelper;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.GroupSettingsMenuResponse;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.RefreshFrom;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.model.EnterGroupLimitParams;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.RoundedLinearLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class GroupEnterLimitFragment extends AbstractC1866010yY8 {
    public static final float u = UIUtils.dip2Px(C1740710vI2.LIZJ(), 18.0f);
    public static final float v = UIUtils.dip2Px(C1740710vI2.LIZJ(), 8.0f);
    public static final float w = UIUtils.dip2Px(C1740710vI2.LIZJ(), 20.0f);
    public EnterGroupLimitParams e;
    public Function1<? super GroupSettingsMenuResponse, Unit> f;
    public C1832920xgl l;

    /* renamed from: m, reason: collision with root package name */
    public ConversationModelImpl f10618m;
    public boolean n;
    public int o;
    public boolean p;

    /* renamed from: t, reason: collision with root package name */
    public List<C1832960xgp> f10619t;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 344));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 345));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 420));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 421));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(556));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(557));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(599));

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "group_enter_limit";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/group/impl/business/setting/ui/GroupEnterLimitFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GroupEnterLimitFragment";
    }

    public final ImTextTitleBar getTitleBar() {
        return (ImTextTitleBar) this.h.getValue();
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        MutableLiveData<GroupSettingsMenuResponse> mutableLiveData;
        MutableLiveData<GroupSettingsMenuResponse> mutableLiveData2;
        super.onDestroy();
        ConversationModelImpl conversationModelImpl = this.f10618m;
        GroupSettingsMenuResponse value = null;
        if (conversationModelImpl != null) {
            String str = conversationModelImpl.LIZIZ;
            if (str == null) {
                str = "";
            }
            boolean z = false;
            for (Map.Entry entry : ((Map) this.r.getValue()).entrySet()) {
                String str2 = (String) entry.getKey();
                String str3 = (String) ((Map) this.q.getValue()).get(entry.getKey());
                if (str3 == null) {
                    for (Set<String> set : (List) this.s.getValue()) {
                        if (set.contains(entry.getKey())) {
                            for (String str4 : set) {
                                if (!TextUtils.isEmpty((CharSequence) ((Map) this.q.getValue()).get(str4))) {
                                    str3 = (String) ((Map) this.q.getValue()).get(str4);
                                    str2 = str4;
                                }
                            }
                        }
                    }
                }
                if (!Intrinsics.areEqual(str3, entry.getValue())) {
                    String str5 = "0";
                    if (str3 == null) {
                        str3 = "0";
                    }
                    String strIV = IV(str2, str3);
                    String str6 = (String) entry.getKey();
                    String str7 = (String) entry.getValue();
                    if (str7 != null) {
                        str5 = str7;
                    }
                    String strIV2 = IV(str6, str5);
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJJIFFI("conversation_id", str);
                    c1849320y7D.LJJIFFI("from_status", strIV);
                    c1849320y7D.LJJIFFI("to_status", strIV2);
                    C1866710yZG.LJFF("chat_join_allowance_edit", c1849320y7D.builder());
                    z = true;
                }
            }
            if (z) {
                EventBusWrapper.post(new C1830460xcn(RefreshFrom.GROUP_ENTER_LIMIT.getValue(), str, null));
            }
        }
        C1832920xgl c1832920xgl = this.l;
        if (c1832920xgl != null && (mutableLiveData2 = c1832920xgl.b) != null) {
            mutableLiveData2.postValue(mutableLiveData2.getValue());
        }
        Function1<? super GroupSettingsMenuResponse, Unit> function1 = this.f;
        if (function1 != null) {
            C1832920xgl c1832920xgl2 = this.l;
            if (c1832920xgl2 != null && (mutableLiveData = c1832920xgl2.b) != null) {
                value = mutableLiveData.getValue();
            }
            function1.invoke(value);
        }
        ((Map) this.r.getValue()).clear();
        ((Map) this.q.getValue()).clear();
        ((List) this.s.getValue()).clear();
    }

    public final String IV(String str, String str2) {
        C1832960xgp c1832960xgp;
        C397450FbQ c397450FbQ;
        String strLIZIZ;
        Object next;
        String strLIZJ;
        List<C1832960xgp> listLJ;
        Object next2;
        List<C1832960xgp> list = this.f10619t;
        String strLIZIZ2 = null;
        boolean z = false;
        if (list != null) {
            c1832960xgp = null;
            for (C1832960xgp c1832960xgp2 : list) {
                if (C1832910xgk.LIZJ(c1832960xgp2) == 3) {
                    C1833040xgx c1833040xgxLJIIIZ = c1832960xgp2.LJIIIZ();
                    if (c1833040xgxLJIIIZ != null && (listLJ = c1833040xgxLJIIIZ.LJ()) != null) {
                        Iterator<T> it = listLJ.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next2 = it.next();
                                if (Intrinsics.areEqual(((C1832960xgp) next2).LJ(), str)) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        c1832960xgp2 = (C1832960xgp) next2;
                        if (c1832960xgp2 != null) {
                            z = true;
                            c1832960xgp = c1832960xgp2;
                        }
                    }
                } else if (Intrinsics.areEqual(c1832960xgp2.LJ(), str)) {
                    c1832960xgp = c1832960xgp2;
                } else {
                    List<C1832960xgp> listLIZJ = c1832960xgp2.LIZJ();
                    if (listLIZJ != null) {
                        for (C1832960xgp c1832960xgp3 : listLIZJ) {
                            if (Intrinsics.areEqual(c1832960xgp3.LJ(), str)) {
                                c1832960xgp = c1832960xgp3;
                            }
                        }
                    }
                }
            }
        } else {
            c1832960xgp = null;
        }
        if (c1832960xgp == null) {
            return "";
        }
        List<C397450FbQ> listLJIIIIZZ = c1832960xgp.LJIIIIZZ();
        if (listLJIIIIZZ != null) {
            Iterator<T> it2 = listLJIIIIZZ.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    C397450FbQ c397450FbQ2 = (C397450FbQ) next;
                    if (c397450FbQ2 != null) {
                        strLIZJ = c397450FbQ2.LIZJ();
                    } else {
                        strLIZJ = null;
                    }
                    if (Intrinsics.areEqual(strLIZJ, str2)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c397450FbQ = (C397450FbQ) next;
        } else {
            c397450FbQ = null;
        }
        if (Intrinsics.areEqual(str2, "0") && z) {
            if (c397450FbQ == null || (strLIZIZ = c397450FbQ.LIZIZ()) == null) {
                return "";
            }
            return strLIZIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1832960xgp.LJI());
        sb.append(':');
        if (c397450FbQ != null) {
            strLIZIZ2 = c397450FbQ.LIZIZ();
        }
        sb.append(strLIZIZ2);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [X.0xgs] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        int i;
        boolean z2;
        String string;
        Serializable serializable;
        MutableLiveData<Boolean> mutableLiveData;
        int groupCreateType;
        ImTextTitleBar titleBar;
        MutableLiveData<GroupSettingsMenuResponse> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        View leftView;
        String subTitle;
        String mainTitle;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        int marginTop = 0;
        if (arguments != null) {
            z = arguments.getBoolean("live_half_screen", false);
        } else {
            z = false;
        }
        this.n = z;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            i = arguments2.getInt("parent_height", 0);
        } else {
            i = 0;
        }
        this.o = i;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            z2 = arguments3.getBoolean("key_live_self_group", false);
        } else {
            z2 = false;
        }
        this.p = z2;
        Bundle arguments4 = getArguments();
        Integer numValueOf = null;
        if (arguments4 != null) {
            string = arguments4.getString("conversation_id");
        } else {
            string = null;
        }
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            serializable = arguments5.getSerializable("key_enter_params");
        } else {
            serializable = null;
        }
        this.e = (EnterGroupLimitParams) serializable;
        if (string != null && string.length() != 0) {
            ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(string);
            this.f10618m = conversationModelImplLIZ;
            Conversation conversationLIZIZ = conversationModelImplLIZ.LIZIZ();
            if (conversationLIZIZ != null) {
                C1832920xgl c1832920xgl = (C1832920xgl) ViewModelProviders.of(this).get(C1832920xgl.class);
                this.l = c1832920xgl;
                if (c1832920xgl != null) {
                    c1832920xgl.c = this.e;
                    c1832920xgl.Yk1(C522410KUa.LIZIZ(-1, ConversationExtKt.LJJJJ(conversationLIZIZ)), conversationLIZIZ.getConversationShortId(), null);
                }
            }
        } else if (getActivity() != null) {
            if (this.l == null) {
                FragmentActivity activity = getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                this.l = (C1832920xgl) ViewModelProviders.of(activity).get(C1832920xgl.class);
            }
            C1832920xgl c1832920xgl2 = this.l;
            if (c1832920xgl2 != null) {
                c1832920xgl2.c = this.e;
            }
            EnterGroupLimitParams enterGroupLimitParams = this.e;
            if (enterGroupLimitParams != null && enterGroupLimitParams.getFetchDataWhenEnter()) {
                C1832920xgl c1832920xgl3 = this.l;
                if (c1832920xgl3 != null) {
                    EnterGroupLimitParams enterGroupLimitParams2 = this.e;
                    if (enterGroupLimitParams2 != null) {
                        groupCreateType = enterGroupLimitParams2.getGroupCreateType();
                    } else {
                        groupCreateType = 0;
                    }
                    EnterGroupLimitParams enterGroupLimitParams3 = this.e;
                    if (enterGroupLimitParams3 != null) {
                        numValueOf = Integer.valueOf(enterGroupLimitParams3.getGroupType());
                    }
                    c1832920xgl3.Yk1(groupCreateType, 0L, String.valueOf(numValueOf));
                }
            } else {
                C1832920xgl c1832920xgl4 = this.l;
                if (c1832920xgl4 != null && (mutableLiveData = c1832920xgl4.a) != null) {
                    mutableLiveData.postValue(Boolean.FALSE);
                }
            }
        }
        View view2 = (View) this.g.getValue();
        if (view2 != null) {
            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0xgu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view3;
                    GroupEnterLimitFragment groupEnterLimitFragment = this.a;
                    if ((groupEnterLimitFragment.p || groupEnterLimitFragment.n) && (view3 = (View) groupEnterLimitFragment.g.getValue()) != null) {
                        IMViewExtKt.LJII(view3, DuxUnitExtensionKt.dp2px(8));
                    }
                }
            });
        }
        if (this.p) {
            RoundedLinearLayout roundedLinearLayout = (RoundedLinearLayout) this.g.getValue();
            if (roundedLinearLayout != null) {
                roundedLinearLayout.setRadius((int) w);
            }
        } else if (this.n) {
            RoundedLinearLayout roundedLinearLayout2 = (RoundedLinearLayout) this.g.getValue();
            if (roundedLinearLayout2 != null) {
                roundedLinearLayout2.setRadius((int) v);
            }
        } else if (getActivity() != null && (getActivity() instanceof GroupManagerSettingActivity)) {
            C0XKR.LIZ(this);
        }
        ImTextTitleBar titleBar2 = getTitleBar();
        if (titleBar2 != null) {
            GroupEntryLimitPageConfig groupEntryLimitPageConfig = IMGroupReviewSetting.LIZ().getGroupEntryLimitPageConfig();
            if (groupEntryLimitPageConfig == null || (mainTitle = groupEntryLimitPageConfig.getMainTitle()) == null) {
                mainTitle = "进群条件";
            }
            titleBar2.setTitle(mainTitle);
        }
        ImTextTitleBar titleBar3 = getTitleBar();
        if (titleBar3 != null) {
            GroupEntryLimitPageConfig groupEntryLimitPageConfig2 = IMGroupReviewSetting.LIZ().getGroupEntryLimitPageConfig();
            if (groupEntryLimitPageConfig2 == null || (subTitle = groupEntryLimitPageConfig2.getSubTitle()) == null) {
                subTitle = "达到条件后才可加入群聊";
            }
            titleBar3.setHint(subTitle);
        }
        ImTextTitleBar titleBar4 = getTitleBar();
        if (titleBar4 != null) {
            titleBar4.setTitleLayoutContentCenter(true);
        }
        EnterGroupLimitParams enterGroupLimitParams4 = this.e;
        if (enterGroupLimitParams4 != null && enterGroupLimitParams4.getMarginTop() > 0) {
            ImTextTitleBar titleBar5 = getTitleBar();
            EnterGroupLimitParams enterGroupLimitParams5 = this.e;
            if (enterGroupLimitParams5 != null) {
                marginTop = enterGroupLimitParams5.getMarginTop();
            }
            IMViewExtKt.setTopMargin(titleBar5, marginTop);
        }
        ImTextTitleBar titleBar6 = getTitleBar();
        if (titleBar6 != null && (leftView = titleBar6.getLeftView()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(leftView, new ACListenerS40S0100000_2(this, 2632));
        }
        C1832920xgl c1832920xgl5 = this.l;
        if (c1832920xgl5 != null && (mutableLiveData3 = c1832920xgl5.a) != null) {
            mutableLiveData3.observe(getViewLifecycleOwner(), new AObjectS157S0100000_19(this, 72));
        }
        final ?? r5 = new Function3<C1832960xgp, String, Function0<? extends Unit>, Unit>() { // from class: X.0xgs
            @Override // kotlin.jvm.functions.Function3
            public final Unit invoke(C1832960xgp c1832960xgp, String str, Function0<? extends Unit> function0) {
                Conversation conversationLIZIZ2;
                GroupSettingsMenuResponse value;
                String strLJJLIIJ;
                final C1832960xgp menuGroup = c1832960xgp;
                final String str2 = str;
                final Function0<? extends Unit> successCallback = function0;
                Intrinsics.checkNotNullParameter(menuGroup, "menuGroup");
                Intrinsics.checkNotNullParameter(successCallback, "successCallback");
                ConversationModelImpl conversationModelImpl = this.a.f10618m;
                if (conversationModelImpl != null && (conversationLIZIZ2 = conversationModelImpl.LIZIZ()) != null) {
                    C1832920xgl c1832920xgl6 = this.a.l;
                    String str3 = "{}";
                    if (c1832920xgl6 != null && (value = c1832920xgl6.b.getValue()) != null && (strLJJLIIJ = value.LJJLIIJ()) != null) {
                        str3 = strLJJLIIJ;
                    }
                    String strLJ = menuGroup.LJ();
                    String str4 = "";
                    if (strLJ == null) {
                        strLJ = "";
                    }
                    if (str2 != null) {
                        str4 = str2;
                    }
                    List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new Pair(strLJ, str4));
                    final GroupEnterLimitFragment groupEnterLimitFragment = this.a;
                    GroupEntryLimitHelper.LIZIZ(conversationLIZIZ2, str3, listListOf, new IRequestListener<Void>() { // from class: X.0xgt
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            Context activity2 = groupEnterLimitFragment.getActivity();
                            if (activity2 == null) {
                                activity2 = C1740710vI2.LIZJ();
                            }
                            C398470Fd4.LIZJ(activity2, iMError, true);
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Void r4) {
                            ((Map) groupEnterLimitFragment.r.getValue()).put(menuGroup.LJ(), str2);
                            C1832920xgl c1832920xgl7 = groupEnterLimitFragment.l;
                            if (c1832920xgl7 != null) {
                                c1832920xgl7.bl1(menuGroup.LJ(), str2);
                            }
                            successCallback.invoke();
                        }
                    });
                } else {
                    C1832920xgl c1832920xgl7 = this.a.l;
                    if (c1832920xgl7 != null) {
                        c1832920xgl7.bl1(menuGroup.LJ(), str2);
                    }
                    successCallback.invoke();
                }
                return Unit.INSTANCE;
            }
        };
        final AObjectS326S0100000_36 aObjectS326S0100000_36 = new AObjectS326S0100000_36(this, 3);
        final AObjectS515S0100000_36 aObjectS515S0100000_36 = new AObjectS515S0100000_36(this, 1);
        C1832920xgl c1832920xgl6 = this.l;
        if (c1832920xgl6 != null && (mutableLiveData2 = c1832920xgl6.b) != null) {
            mutableLiveData2.observe(getViewLifecycleOwner(), new Observer() { // from class: X.0xgr
                /* JADX WARN: Removed duplicated region for block: B:60:0x0123  */
                @Override // androidx.lifecycle.Observer
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onChanged(java.lang.Object r17) {
                    /*
                        Method dump skipped, instructions count: 305
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1832980xgr.onChanged(java.lang.Object):void");
                }
            });
        }
        if (this.n && (titleBar = getTitleBar()) != null) {
            titleBar.LIZ();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1817, viewGroup, false);
    }
}

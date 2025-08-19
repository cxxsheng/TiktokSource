package com.ss.android.ugc.aweme.im.group.impl.business.join.dialog;

import X.C0FQE;
import X.C0LKR;
import X.C1320704zS;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1754270vdu;
import X.C1835430xko;
import X.C1837000xnL;
import X.C1837050xnQ;
import X.C1837240xnj;
import X.C1837250xnk;
import X.C1838770xqC;
import X.C1838840xqJ;
import X.C1865790yXm;
import X.C1866710yZG;
import X.InterfaceC1836980xnJ;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.ThirdEnterGroupDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupCheckInfo;
import com.ss.android.ugc.aweme.im.group.impl.business.join.router.GroupJoinDialogActivity;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class ThirdEnterGroupDialog extends BaseEnterGroupDialogFragment {
    public static final C1837000xnL Companion = new Object() { // from class: X.0xnL
    };
    public SimpleDraweeView avatarIv;
    public Consumer<Boolean> callback;
    public ImageView close;
    public DmtTextView confirmBtn;
    public C1837050xnQ dialogParams;
    public Function0<Unit> dismissCallBack;
    public boolean isSuccessAddGroup;
    public C1837250xnk mThirdEnterGroupDelegate;
    public TextView nameTv;
    public C1837240xnj viewModel;

    public final int getDialogType() {
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.BaseEnterGroupDialogFragment
    public int getResId() {
        return R.layout.__res_0x7f0d178f;
    }

    public final Consumer<Boolean> getCallback() {
        return this.callback;
    }

    public final C1837050xnQ getDialogParams() {
        return this.dialogParams;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        dismissAllowingStateLoss();
        Function0<Unit> function0 = this.dismissCallBack;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void initClickListener() {
        DmtTextView dmtTextView = this.confirmBtn;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS43S0100000_6(this, 502));
        }
        ImageView imageView = this.close;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2590));
        }
    }

    private final void initLiveDataObserver() {
        ComponentActivity componentActivity;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        Context context = getContext();
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null) {
            C1837240xnj c1837240xnj = this.viewModel;
            if (c1837240xnj != null && (mutableLiveData2 = c1837240xnj.g) != null) {
                mutableLiveData2.observe(componentActivity, new C1320704zS(new ALambdaS920S0100000_36(this, 189)));
            }
            C1837240xnj c1837240xnj2 = this.viewModel;
            if (c1837240xnj2 != null && (mutableLiveData = c1837240xnj2.h) != null) {
                mutableLiveData.observe(componentActivity, new C1320704zS(new ALambdaS920S0100000_36(this, BuildConfig.VERSION_CODE)));
            }
        }
    }

    private final void initViewModel() {
        C1837240xnj c1837240xnj;
        int iIntValue;
        String innerPushEnterFrom;
        if (getHost() != null && (c1837240xnj = (C1837240xnj) ViewModelProviders.of(this).get(C1837240xnj.class)) != null) {
            this.viewModel = c1837240xnj;
            C1837050xnQ c1837050xnQ = this.dialogParams;
            if (c1837050xnQ != null) {
                Integer num = c1837050xnQ.LIZJ;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                c1837240xnj.b = iIntValue;
                c1837240xnj.a = c1837050xnQ.LIZLLL;
                c1837240xnj.c = c1837050xnQ.LJIIIIZZ;
                String str = c1837050xnQ.LJIIZILJ;
                if (str != null && str.length() != 0) {
                    innerPushEnterFrom = c1837050xnQ.LJIIZILJ;
                } else {
                    IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
                    if (proxy != null) {
                        innerPushEnterFrom = proxy.getInnerPushEnterFrom();
                    }
                    innerPushEnterFrom = "others";
                    c1837240xnj.d = innerPushEnterFrom;
                }
                if (innerPushEnterFrom == null) {
                    innerPushEnterFrom = "others";
                }
                c1837240xnj.d = innerPushEnterFrom;
            }
        }
    }

    private final void initViewRefs() {
        DmtTextView dmtTextView;
        ImageView imageView;
        SimpleDraweeView simpleDraweeView;
        View rootView = getRootView();
        TextView textView = null;
        if (rootView != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.c_b);
        } else {
            dmtTextView = null;
        }
        this.confirmBtn = dmtTextView;
        View rootView2 = getRootView();
        if (rootView2 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id.close);
        } else {
            imageView = null;
        }
        this.close = imageView;
        View rootView3 = getRootView();
        if (rootView3 != null) {
            simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView3, R.id.avatar_iv);
        } else {
            simpleDraweeView = null;
        }
        this.avatarIv = simpleDraweeView;
        View rootView4 = getRootView();
        if (rootView4 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView4, R.id.si5);
        }
        this.nameTv = textView;
        this.mThirdEnterGroupDelegate = new C1837250xnk(this.confirmBtn, new ALambdaS837S0100000_6(this, 302));
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        C1837240xnj c1837240xnj;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        MutableLiveData<Integer> mutableLiveData2;
        Integer value2;
        super.dismissAllowingStateLoss();
        C1837240xnj c1837240xnj2 = this.viewModel;
        if ((c1837240xnj2 != null && (mutableLiveData2 = c1837240xnj2.g) != null && (value2 = mutableLiveData2.getValue()) != null && value2.intValue() == 3) || ((c1837240xnj = this.viewModel) != null && (mutableLiveData = c1837240xnj.g) != null && (value = mutableLiveData.getValue()) != null && value.intValue() == 12)) {
            this.isSuccessAddGroup = true;
        }
        Consumer<Boolean> consumer = this.callback;
        if (consumer != null) {
            consumer.accept(Boolean.valueOf(this.isSuccessAddGroup));
        }
    }

    public final void enterGroup() {
        HashMap map;
        String checkExt;
        GroupCheckInfo groupCheckInfo;
        String conversationId;
        String str;
        final C1837240xnj c1837240xnj = this.viewModel;
        if (c1837240xnj != null) {
            Integer value = c1837240xnj.g.getValue();
            if (value != null && value.intValue() == 9 && (groupCheckInfo = c1837240xnj.f) != null && (conversationId = groupCheckInfo.getConversationId()) != null) {
                if (c1837240xnj.b == 25) {
                    str = "click_game_group_url";
                } else {
                    str = "inner_third";
                }
                HashMap map2 = new HashMap();
                map2.put("to_conversation_id", conversationId);
                map2.put("enter_from", str);
                C1866710yZG.LJFF("im_apply_for_group", map2);
            }
            InterfaceC1836980xnJ interfaceC1836980xnJJoin = C1838840xqJ.LIZIZ.join();
            GroupCheckInfo groupCheckInfo2 = c1837240xnj.f;
            String conversationId2 = null;
            if (groupCheckInfo2 != null && (checkExt = groupCheckInfo2.getCheckExt()) != null) {
                map = new HashMap();
                try {
                    JSONObject jSONObject = new JSONObject(checkExt);
                    Iterator<String> itKeys = jSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, jSONObject.get(next).toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.jo.vm.thi10", "gengrmem1p", "java/lang/Exception", ProfileManager.VERSION);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    IMLog.LIZJ(message);
                }
            } else {
                map = null;
            }
            GroupCheckInfo groupCheckInfo3 = c1837240xnj.f;
            if (groupCheckInfo3 != null) {
                conversationId2 = groupCheckInfo3.getConversationId();
            }
            AddGroupMemberParams addGroupMemberParams = new AddGroupMemberParams(conversationId2);
            addGroupMemberParams.LIZLLL(CollectionsKt__CollectionsJVMKt.listOf(IMUser.Companion.fromUser(C0FQE.LIZIZ())));
            addGroupMemberParams.LJII("ThirdEnterGroupViewModel");
            addGroupMemberParams.LJI(c1837240xnj.d);
            addGroupMemberParams.LIZ(map);
            addGroupMemberParams.LJII("ThirdEnterGroupDialog");
            addGroupMemberParams.LJI = new IRequestListener2<List<? extends Member>>() { // from class: X.0xni
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Object obj) {
                    CrashlyticsWrapper.log("GroupInviteDialog enterGroup success");
                    ThirdEnterGroupDialog thirdEnterGroupDialog = this.a;
                    thirdEnterGroupDialog.isSuccessAddGroup = true;
                    thirdEnterGroupDialog.startGroupChat();
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    Integer numValueOf;
                    Integer numValueOf2;
                    String statusMsg;
                    Long lValueOf;
                    String checkMsg;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GroupInviteDialog enterGroup failed: ");
                    C1837250xnk c1837250xnk = null;
                    if (iMError != null) {
                        numValueOf = Integer.valueOf(iMError.getCode());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(", ");
                    if (iMError != null) {
                        numValueOf2 = Integer.valueOf(iMError.getStatus());
                    } else {
                        numValueOf2 = null;
                    }
                    sb.append(numValueOf2);
                    sb.append(", ");
                    if (iMError != null) {
                        statusMsg = iMError.getStatusMsg();
                    } else {
                        statusMsg = null;
                    }
                    sb.append(statusMsg);
                    sb.append(", ");
                    if (iMError != null) {
                        lValueOf = Long.valueOf(iMError.getCheck());
                    } else {
                        lValueOf = null;
                    }
                    sb.append(lValueOf);
                    sb.append(", ");
                    if (iMError != null) {
                        checkMsg = iMError.getCheckMsg();
                    } else {
                        checkMsg = null;
                    }
                    sb.append(checkMsg);
                    CrashlyticsWrapper.log(StringBuilderCache.release(sb));
                    CheckMsgInfo checkMsgInfoLIZJ = C398470Fd4.LIZJ(this.a.getContext(), iMError, true);
                    if (checkMsgInfoLIZJ != null) {
                        C1837240xnj c1837240xnj2 = c1837240xnj;
                        ThirdEnterGroupDialog thirdEnterGroupDialog = this.a;
                        try {
                            C1835800xlP.LJ(checkMsgInfoLIZJ, iMError);
                            MutableLiveData<Integer> mutableLiveData = c1837240xnj2.g;
                            C1837250xnk c1837250xnk2 = thirdEnterGroupDialog.mThirdEnterGroupDelegate;
                            if (c1837250xnk2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mThirdEnterGroupDelegate");
                            } else {
                                c1837250xnk = c1837250xnk2;
                            }
                            Integer statusCode = checkMsgInfoLIZJ.getStatusCode();
                            c1837250xnk.getClass();
                            mutableLiveData.setValue(Integer.valueOf(C1837250xnk.LIZ(11, statusCode)));
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.gr.im.bu.jo.di.ThirdEnterGroupDialog$enterGroup$1$1$1", "ofai1", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    }
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener2
                public final void onSuccessWithInfo(List<? extends Member> list, IMError iMError) {
                    CrashlyticsWrapper.log("GroupInviteDialog enterGroup success with info");
                    ThirdEnterGroupDialog thirdEnterGroupDialog = this.a;
                    thirdEnterGroupDialog.isSuccessAddGroup = true;
                    thirdEnterGroupDialog.startGroupChat();
                    C1835800xlP.LIZLLL(iMError);
                }
            };
            interfaceC1836980xnJJoin.LJIIIIZZ(addGroupMemberParams);
        }
    }

    public final void startGroupChat() {
        String conversationId;
        if (C1865790yXm.LJI()) {
            C1745020vOz.LIZLLL(getContext(), R.string.__res_0x7f113ed2);
            return;
        }
        if (!(getContext() instanceof GroupJoinDialogActivity) && !C1865790yXm.LJIILIIL(C1740710vI2.LJ())) {
            C1745020vOz.LIZLLL(getContext(), R.string.__res_0x7f113ed2);
            return;
        }
        C1837240xnj c1837240xnj = this.viewModel;
        if (c1837240xnj != null) {
            HashMap map = new HashMap();
            Map<String, String> map2 = c1837240xnj.c;
            if (map2 != null) {
                map.putAll(map2);
            }
            map.put("enter_chat_create_group_type", "231");
            C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
            GroupCheckInfo groupCheckInfo = c1837240xnj.f;
            if (groupCheckInfo != null) {
                conversationId = groupCheckInfo.getConversationId();
            } else {
                conversationId = null;
            }
            c0lkr.LIZLLL = conversationId;
            c0lkr.LJI = c1837240xnj.d;
            c0lkr.LJII = MiPushCommandMessage.KEY_COMMAND;
            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
            businessExtra.setEnterFromEnum(8);
            c0lkr.LJIIIIZZ = businessExtra;
            c0lkr.LIZIZ(map);
            C1754270vdu.LIZIZ().LJJLIIIJJI(getContext(), c0lkr.LIZ(), null);
        }
        dismissAllowingStateLoss();
    }

    public final void setCallback(Consumer<Boolean> consumer) {
        this.callback = consumer;
    }

    public final void setDialogParams(C1837050xnQ c1837050xnQ) {
        this.dialogParams = c1837050xnQ;
    }

    public final void setDismissCallBack(Function0<Unit> function0) {
        this.dismissCallBack = function0;
    }

    public final void setSuccessAddGroupCallBack(Consumer<Boolean> consumer) {
        this.callback = consumer;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initViewModel();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViewRefs();
        initClickListener();
        initLiveDataObserver();
        C1837240xnj c1837240xnj = this.viewModel;
        if (c1837240xnj != null) {
            c1837240xnj.Yk1();
        }
    }

    public final void updateDialogView(GroupCheckInfo groupCheckInfo, int i) {
        int iLIZ;
        MutableLiveData<Integer> mutableLiveData;
        C1837250xnk c1837250xnk = null;
        if (groupCheckInfo != null) {
            refreshGroupInfoView(groupCheckInfo.getSecondGroupAvatar(), C1723450uqC.LIZ().LJII(groupCheckInfo.getConversationId()), groupCheckInfo.getGroupAvatar(), groupCheckInfo.getGroupName(), groupCheckInfo.getGroupMemberCount());
            C1837250xnk c1837250xnk2 = this.mThirdEnterGroupDelegate;
            if (c1837250xnk2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mThirdEnterGroupDelegate");
            } else {
                c1837250xnk = c1837250xnk2;
            }
            Integer numValueOf = Integer.valueOf(i);
            c1837250xnk.getClass();
            iLIZ = C1837250xnk.LIZ(1, numValueOf);
        } else {
            C1837250xnk c1837250xnk3 = this.mThirdEnterGroupDelegate;
            if (c1837250xnk3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mThirdEnterGroupDelegate");
            } else {
                c1837250xnk = c1837250xnk3;
            }
            Integer numValueOf2 = Integer.valueOf(i);
            c1837250xnk.getClass();
            iLIZ = C1837250xnk.LIZ(1, numValueOf2);
            if (iLIZ == 1) {
                iLIZ = 6;
            }
        }
        C1837240xnj c1837240xnj = this.viewModel;
        if (c1837240xnj != null && (mutableLiveData = c1837240xnj.g) != null) {
            mutableLiveData.setValue(Integer.valueOf(iLIZ));
        }
    }

    public final void showDialog(FragmentManager fragmentManager, String fragmentTag, C1837050xnQ dialogParams) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(fragmentTag, "fragmentTag");
        Intrinsics.checkNotNullParameter(dialogParams, "dialogParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showDialog fragmentTag = ");
        sb.append(fragmentTag);
        IMLog.i(StringBuilderCache.release(sb));
        this.dialogParams = dialogParams;
        show(fragmentManager, fragmentTag);
    }

    private final void refreshGroupInfoView(String str, Conversation conversation, String str2, String str3, Integer num) {
        String name;
        ConversationCoreInfo coreInfo;
        if (str != null && str.length() != 0) {
            ImFrescoHelper.LIZIZ(this.avatarIv, str, "ThirdEnterGroupDialog");
        } else if (str2 != null && str2.length() != 0) {
            ImFrescoHelper.LIZIZ(this.avatarIv, str2, "ThirdEnterGroupDialog2");
        } else {
            SimpleDraweeView simpleDraweeView = this.avatarIv;
            C1838770xqC.LIZ.getClass();
            ImFrescoHelper.LIZIZ(simpleDraweeView, C1835430xko.LIZ(conversation), "ThirdEnterGroupDialog1");
        }
        if (str3 != null && str3.length() != 0) {
            TextView textView = this.nameTv;
            if (textView != null) {
                textView.setText(str3);
            }
        } else {
            TextView textView2 = this.nameTv;
            if (textView2 != null) {
                if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null) {
                    name = coreInfo.getName();
                } else {
                    name = null;
                }
                textView2.setText(name);
            }
        }
        TextView textView3 = this.nameTv;
        if (textView3 != null) {
            textView3.requestLayout();
        }
    }
}

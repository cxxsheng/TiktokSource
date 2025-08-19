package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.AbstractC1834280xix;
import X.C06SA;
import X.C0MS0;
import X.C1723450uqC;
import X.C1749930vWu;
import X.C1754620veT;
import X.InterfaceC1847080y3b;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.service.IEmojiService;
import com.ss.android.ugc.aweme.im.abtest.IMGroupChatConfigSetting;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupDescFragment;
import com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS973S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class GroupDescFragment extends IMBaseFragment {
    public static final /* synthetic */ int k = 0;
    public ImTextTitleBar g;
    public EditText h;
    public String j;

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final String getFragmentTag() {
        return "GroupDescFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1809;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/group/impl/business/setting/ui/GroupDescFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GroupDescFragment";
    }

    public GroupDescFragment() {
        super(null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, X.InterfaceC1834940xk1
    public final boolean jN() {
        onBackPressed();
        return true;
    }

    public final String getConversationId() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString("conversation_id");
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final View vV() {
        EditText editText = this.h;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etDesc");
            return null;
        }
        return editText;
    }

    public final void AV() {
        BV(false);
        FragmentActivity activity = getActivity();
        EditText editText = this.h;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etDesc");
            editText = null;
        }
        C1749930vWu.LIZJ(activity, editText);
        final String desc = zV();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        String conversationId = getConversationId();
        if (conversationId == null) {
            return;
        }
        ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(conversationId);
        final String conversationId2 = getConversationId();
        AbstractC1834280xix<Conversation> abstractC1834280xix = new AbstractC1834280xix<Conversation>(conversationId2) { // from class: X.0xik
            @Override // X.AbstractC1834280xix
            public final C1834290xiy LIZ() {
                return new C1834290xiy("v1/conversation/set_core_info", jCurrentTimeMillis, "desc", "GroupDescFragment", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushMessage.KEY_CONTENT, desc)));
            }

            @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                super.onFailure(iMError);
                this.b.BV(true);
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GroupDescFragment update group desc failed: ");
                sb.append(iMError);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                C398470Fd4.LIZJ(C1740710vI2.LIZJ(), iMError, true);
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccess(java.lang.Object r7) {
                /*
                    r6 = this;
                    com.bytedance.im.core.model.Conversation r7 = (com.bytedance.im.core.model.Conversation) r7
                    super.onSuccess(r7)
                    android.content.Context r1 = X.C1740710vI2.LIZJ()
                    r0 = 2131839418(0x7f1149ba, float:1.9312087E38)
                    X.C1745020vOz.LIZLLL(r1, r0)
                    java.lang.String r5 = r6.a
                    com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupDescFragment r0 = r6.b
                    android.os.Bundle r1 = r0.getArguments()
                    r4 = 0
                    if (r1 == 0) goto L45
                    java.lang.String r0 = "enter_from"
                    java.lang.String r3 = r1.getString(r0)
                L20:
                    if (r7 == 0) goto L41
                    java.lang.String r2 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJJLZIJ(r7)
                    com.bytedance.im.core.model.Member r0 = r7.getMember()
                    if (r0 == 0) goto L43
                    int r1 = r0.getRole()
                L30:
                    java.lang.String r0 = "click_button"
                    X.C1854550yFe.LJJJJI(r1, r5, r3, r0, r2)
                    com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupDescFragment r0 = r6.b
                    X.06SA r1 = r0.e
                    if (r1 == 0) goto L40
                    r0 = -9999(0xffffffffffffd8f1, float:NaN)
                    r1.x(r0, r4)
                L40:
                    return
                L41:
                    java.lang.String r2 = ""
                L43:
                    r1 = -1
                    goto L30
                L45:
                    r3 = r4
                    goto L20
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1834150xik.onSuccess(java.lang.Object):void");
            }
        };
        Intrinsics.checkNotNullParameter(desc, "desc");
        conversationModelImplLIZ.LJIJJ().q0(desc, abstractC1834280xix);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void initParams() {
        boolean z;
        ConversationCoreInfo coreInfo;
        C06SA c06sa;
        String conversationId = getConversationId();
        if (conversationId != null && conversationId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String desc = null;
        if (z && (c06sa = this.e) != null) {
            c06sa.x(-9999, null);
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getConversationId());
        if (conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null) {
            desc = coreInfo.getDesc();
        }
        this.j = desc;
    }

    public final String zV() {
        String string;
        EditText editText = this.h;
        String str = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etDesc");
            editText = null;
        }
        Editable text = editText.getText();
        if (text != null && (string = text.toString()) != null) {
            str = string;
        }
        String strLIZIZ = C0MS0.LIZIZ(str);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "trim(...)");
        return strLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void onBackPressed() {
        ImTextTitleBar imTextTitleBar = this.g;
        if (imTextTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            imTextTitleBar = null;
        }
        ViewGroup rightView = imTextTitleBar.getRightView();
        if (rightView != null && !rightView.isEnabled()) {
            C06SA c06sa = this.e;
            if (c06sa != null) {
                c06sa.x(-9999, null);
                return;
            }
            return;
        }
        Context context = getContext();
        if (context == null) {
            return;
        }
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.title(R.string.__res_0x7f114365);
        duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f11404b, new ALambdaS973S0100000_36(this, 14));
        duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f1148b8, new ALambdaS973S0100000_36(this, 15));
        duxAlertDialogBuilder.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [android.widget.EditText] */
    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void initView() {
        View viewRequireView = requireView();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRequireView, R.id.title_bar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.g = (ImTextTitleBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRequireView, R.id.hw6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        EditText editText = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.h = editText;
        ImTextTitleBar imTextTitleBar = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etDesc");
            editText = null;
        }
        editText.addTextChangedListener(new TextWatcher() { // from class: X.0xig
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string;
                int groupDesCountLimit;
                GroupDescFragment groupDescFragment = this.a;
                EditText editText2 = groupDescFragment.h;
                if (editText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etDesc");
                    editText2 = null;
                }
                Editable text = editText2.getText();
                if (text != null && (string = text.toString()) != null && string.length() > (groupDesCountLimit = IMGroupChatConfigSetting.LIZ().getGroupDesCountLimit())) {
                    C1745020vOz.LIZJ(groupDescFragment.getContext(), groupDescFragment.getString(R.string.__res_0x7f114117, String.valueOf(groupDesCountLimit)), 12);
                    CharSequence charSequenceSubstring = string.substring(0, IMGroupChatConfigSetting.LIZ().getGroupDesCountLimit());
                    Intrinsics.checkNotNullExpressionValue(charSequenceSubstring, "substring(...)");
                    EditText editText3 = groupDescFragment.h;
                    if (editText3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etDesc");
                        editText3 = null;
                    }
                    if (C404880FnP.LIZIZ) {
                        IEmojiService iEmojiService = EmojiServiceProxy.get();
                        EditText editText4 = groupDescFragment.h;
                        if (editText4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("etDesc");
                            editText4 = null;
                        }
                        charSequenceSubstring = iEmojiService.LJIL(editText4, charSequenceSubstring);
                    }
                    editText3.setText(charSequenceSubstring);
                    EditText editText5 = groupDescFragment.h;
                    if (editText5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("etDesc");
                        editText5 = null;
                    }
                    editText5.setSelection(groupDesCountLimit);
                }
                this.a.CV(null);
            }
        });
        ImTextTitleBar imTextTitleBar2 = this.g;
        if (imTextTitleBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            imTextTitleBar2 = null;
        }
        imTextTitleBar2.setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0xih
            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void R3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void S3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void T3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void U3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void V3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void W3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void X3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final /* synthetic */ void Y3() {
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZ() {
                this.LIZ.AV();
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZIZ() {
                FragmentActivity activity = this.LIZ.getActivity();
                EditText editText2 = this.LIZ.h;
                ImTextTitleBar imTextTitleBar3 = null;
                if (editText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etDesc");
                    editText2 = null;
                }
                C1749930vWu.LIZJ(activity, editText2);
                ImTextTitleBar imTextTitleBar4 = this.LIZ.g;
                if (imTextTitleBar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleBar");
                } else {
                    imTextTitleBar3 = imTextTitleBar4;
                }
                final GroupDescFragment groupDescFragment = this.LIZ;
                TimonTransmit.android_view_View_postDelayed(imTextTitleBar3, new Runnable() { // from class: X.0xii
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        groupDescFragment.onBackPressed();
                    }
                }, 200L);
            }
        });
        EditText editText2 = this.h;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etDesc");
            editText2 = null;
        }
        editText2.setText(this.j);
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        if (GroupConfigsManager.LJJLJ(C1723450uqC.LIZ().LJII(getConversationId()))) {
            EditText editText3 = this.h;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etDesc");
                editText3 = null;
            }
            editText3.requestFocus();
            ?? r0 = this.h;
            if (r0 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("etDesc");
            } else {
                imTextTitleBar = r0;
            }
            C1749930vWu.LJI(0, imTextTitleBar);
            return;
        }
        BV(false);
        ImTextTitleBar imTextTitleBar3 = this.g;
        if (imTextTitleBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
        } else {
            imTextTitleBar = imTextTitleBar3;
        }
        ViewGroup rightView = imTextTitleBar.getRightView();
        if (rightView == null) {
            return;
        }
        ViewExtensionsKt.makeGone(rightView);
    }

    public final void BV(boolean z) {
        CV(Boolean.valueOf(z));
        EditText editText = this.h;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etDesc");
            editText = null;
        }
        editText.setFocusable(z);
        editText.setFocusableInTouchMode(z);
        if (z) {
            EditText editText3 = this.h;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etDesc");
            } else {
                editText2 = editText3;
            }
            editText2.requestFocus();
        }
    }

    public final void CV(Boolean bool) {
        boolean zBooleanValue;
        float f;
        ImTextTitleBar imTextTitleBar = this.g;
        if (imTextTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            imTextTitleBar = null;
        }
        ViewGroup rightView = imTextTitleBar.getRightView();
        if (rightView != null) {
            String strZV = zV();
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else if (strZV.length() > 0 && !Intrinsics.areEqual(strZV, this.j)) {
                zBooleanValue = true;
            } else {
                zBooleanValue = false;
            }
            rightView.setEnabled(zBooleanValue);
            if (rightView.isEnabled()) {
                f = 1.0f;
            } else {
                f = 0.34f;
            }
            rightView.setAlpha(f);
        }
    }
}

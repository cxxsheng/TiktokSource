package com.ss.android.ugc.aweme.im.sdk.detail;

import X.C06SA;
import X.C0FQE;
import X.C0MS0;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1754620veT;
import X.C398470Fd4;
import X.C568800MCl;
import X.InterfaceC1834850xjs;
import X.InterfaceC1847080y3b;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS558S0100000_36;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.detail.EditGroupInfoFragment;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.exview.ImImageView;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public final class EditGroupInfoFragment extends IMBaseFragment {
    public Map<Integer, View> g;
    public boolean h;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10672m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public int q;
    public final Lazy r;
    public Integer s;

    /* renamed from: t, reason: collision with root package name */
    public String f10673t;
    public ConversationModelImpl u;
    public final float v;

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final String getFragmentTag() {
        return "EditGroupInfoFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1818;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/detail/EditGroupInfoFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "EditGroupInfoFragment";
    }

    public EditGroupInfoFragment() {
        this(null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, X.InterfaceC1834940xk1
    public final boolean jN() {
        onBackPressed();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final View vV() {
        return zV();
    }

    public final DmtStatusView AV() {
        return (DmtStatusView) this.n.getValue();
    }

    public final ImTextTitleBar getMTitleBar() {
        return (ImTextTitleBar) this.j.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.g.clear();
    }

    public final DmtEditText zV() {
        return (DmtEditText) this.k.getValue();
    }

    public final void CV() {
        String str;
        Object text = zV().getText();
        if (text == null) {
            text = "";
        }
        final String strLIZIZ = C0MS0.LIZIZ(text.toString());
        FragmentActivity activity = getActivity();
        ConversationModelImpl conversationModelImpl = this.u;
        if (conversationModelImpl != null) {
            str = conversationModelImpl.LIZIZ;
        } else {
            str = null;
        }
        C398470Fd4.LIZIZ(activity, str, new Runnable() { // from class: X.0FeY
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.CharSequence, java.lang.String] */
            @Override // java.lang.Runnable
            public final void run() {
                String str2;
                this.a.AV().showLoading();
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? r0 = strLIZIZ;
                objectRef.element = r0;
                if (TextUtils.isEmpty(r0)) {
                    objectRef.element = "";
                }
                final long jCurrentTimeMillis = System.currentTimeMillis();
                ConversationModelImpl conversationModelImpl2 = this.a.u;
                if (conversationModelImpl2 != null) {
                    String strLIZ = C0FQE.LIZ();
                    strLIZ.toString();
                    T element = objectRef.element;
                    Intrinsics.checkNotNullExpressionValue(element, "element");
                    String str3 = (String) element;
                    final EditGroupInfoFragment editGroupInfoFragment = this.a;
                    ConversationModelImpl conversationModelImpl3 = editGroupInfoFragment.u;
                    if (conversationModelImpl3 != null) {
                        str2 = conversationModelImpl3.LIZIZ;
                    } else {
                        str2 = null;
                    }
                    conversationModelImpl2.LJIIIIZZ(strLIZ, str3, new AbstractC1834280xix<Member>(str2) { // from class: X.0FeX
                        @Override // X.AbstractC1834280xix
                        public final C1834290xiy LIZ() {
                            return new C1834290xiy("v1/conversation/update_participant", jCurrentTimeMillis, "change_alias", "EditGroupInfoFragment", MapsKt__MapsKt.mapOf(TuplesKt.to("member_id", C0FQE.LIZ()), TuplesKt.to(MiPushMessage.KEY_CONTENT, objectRef.element)));
                        }

                        @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            super.onFailure(iMError);
                            editGroupInfoFragment.AV().setVisibility(8);
                            C398470Fd4.LIZJ(editGroupInfoFragment.getContext(), iMError, true);
                        }

                        @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Object obj) {
                            String str4;
                            String str5;
                            super.onSuccess(obj);
                            editGroupInfoFragment.AV().setVisibility(8);
                            if (obj != null) {
                                new C1854550yFe();
                                EditGroupInfoFragment editGroupInfoFragment2 = editGroupInfoFragment;
                                ConversationModelImpl conversationModelImpl4 = editGroupInfoFragment2.u;
                                if (conversationModelImpl4 == null || (str4 = conversationModelImpl4.LIZIZ) == null) {
                                    str4 = "";
                                }
                                String str6 = editGroupInfoFragment2.f10673t;
                                String str7 = objectRef.element;
                                HashMap map = new HashMap();
                                map.put("conversation_id", str4);
                                if (TextUtils.isEmpty(str7)) {
                                    str5 = "remove";
                                } else if (TextUtils.isEmpty(str6)) {
                                    str5 = "add";
                                } else {
                                    str5 = "change";
                                }
                                map.put("action", str5);
                                C1866710yZG.LJFF("edit_group_nick", map);
                                C06SA c06sa = editGroupInfoFragment.c;
                                if (c06sa != null) {
                                    c06sa.x(1, objectRef.element);
                                }
                            }
                        }
                    });
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void initParams() {
        String string;
        Bundle arguments = getArguments();
        Integer numValueOf = null;
        if (arguments != null) {
            numValueOf = Integer.valueOf(arguments.getInt("type", 0));
        }
        this.s = numValueOf;
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string = arguments2.getString("conversationId")) != null && string.length() != 0) {
            this.u = C1754620veT.LIZ(string);
        }
    }

    public final void BV() {
        String str;
        Conversation conversationLIZIZ;
        ConversationCoreInfo coreInfo;
        Object text = zV().getText();
        if (text == null) {
            text = "";
        }
        final String strLIZIZ = C0MS0.LIZIZ(text.toString());
        if (TextUtils.isEmpty(strLIZIZ)) {
            C1745020vOz.LIZIZ(getActivity(), R.string.__res_0x7f114179, 0, 12);
            return;
        }
        if (TextUtils.equals(strLIZIZ, this.f10673t)) {
            return;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        ConversationModelImpl conversationModelImpl = this.u;
        if (conversationModelImpl != null && (conversationLIZIZ = conversationModelImpl.LIZIZ()) != null && (coreInfo = conversationLIZIZ.getCoreInfo()) != null) {
            Map<String, String> ext = coreInfo.getExt();
            if (ext != null && ext.containsKey("a:s_name_operator") && !Intrinsics.areEqual(ext.get("a:s_name_operator"), "0")) {
                booleanRef.element = false;
            }
            if (C568800MCl.LJII(String.valueOf(coreInfo.getOwner()))) {
                booleanRef2.element = true;
            }
        }
        FragmentActivity activity = getActivity();
        ConversationModelImpl conversationModelImpl2 = this.u;
        if (conversationModelImpl2 != null) {
            str = conversationModelImpl2.LIZIZ;
        } else {
            str = null;
        }
        C398470Fd4.LIZIZ(activity, str, new Runnable() { // from class: X.0Fea
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str2;
                this.a.AV().showLoading();
                final long jCurrentTimeMillis = System.currentTimeMillis();
                ConversationModelImpl conversationModelImpl3 = this.a.u;
                if (conversationModelImpl3 != null) {
                    String str3 = strLIZIZ;
                    Intrinsics.checkNotNull(str3);
                    final EditGroupInfoFragment editGroupInfoFragment = this.a;
                    ConversationModelImpl conversationModelImpl4 = editGroupInfoFragment.u;
                    if (conversationModelImpl4 != null) {
                        str2 = conversationModelImpl4.LIZIZ;
                    } else {
                        str2 = null;
                    }
                    final Ref.BooleanRef booleanRef3 = booleanRef2;
                    final Ref.BooleanRef booleanRef4 = booleanRef;
                    final String str4 = strLIZIZ;
                    conversationModelImpl3.LJIILL(str3, new AbstractC1834280xix<Conversation>(str2) { // from class: X.0FeZ
                        @Override // X.AbstractC1834280xix
                        public final C1834290xiy LIZ() {
                            return new C1834290xiy("v1/conversation/set_core_info", jCurrentTimeMillis, "name", "EditGroupInfoFragment", MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushMessage.KEY_CONTENT, str4)));
                        }

                        @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            super.onFailure(iMError);
                            editGroupInfoFragment.AV().setVisibility(8);
                            C398470Fd4.LIZJ(editGroupInfoFragment.getContext(), iMError, true);
                        }

                        @Override // X.AbstractC1834280xix, com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Object obj) {
                            super.onSuccess(obj);
                            editGroupInfoFragment.AV().setVisibility(8);
                            if (obj != null) {
                                new C1854550yFe();
                                ConversationModelImpl conversationModelImpl5 = editGroupInfoFragment.u;
                                Intrinsics.checkNotNull(conversationModelImpl5);
                                C1854550yFe.LLILLL(conversationModelImpl5.LIZIZ, "chat_detail", Boolean.valueOf(booleanRef3.element), booleanRef4.element);
                                C06SA c06sa = editGroupInfoFragment.c;
                                if (c06sa != null) {
                                    c06sa.x(0, obj);
                                }
                            }
                        }
                    });
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void onBackPressed() {
        Integer num = this.s;
        if (num != null && num.intValue() == 0 && (TextUtils.equals(this.f10673t, zV().getText()) || TextUtils.isEmpty(C0MS0.LIZIZ(String.valueOf(zV().getText()))))) {
            C06SA c06sa = this.c;
            if (c06sa != null) {
                c06sa.x(-9999, this.f10673t);
                return;
            }
            return;
        }
        Integer num2 = this.s;
        if (num2 != null && num2.intValue() == 1 && TextUtils.equals(this.f10673t, zV().getText())) {
            C06SA c06sa2 = this.c;
            if (c06sa2 != null) {
                c06sa2.x(-9999, this.f10673t);
                return;
            }
            return;
        }
        DmtDialog.Builder builder = new DmtDialog.Builder(getContext());
        builder.setMessage(R.string.__res_0x7f114365);
        builder.setThemeRes(R.style.Theme_AppCompat_Light_Dialog_Alert);
        builder.setPositiveButton(R.string.__res_0x7f1148b8, new ACListenerS558S0100000_36(this, 9));
        builder.setNegativeButton(R.string.__res_0x7f11404b, new ACListenerS558S0100000_36(this, 10));
        DmtDialog dmtDialogCreate = builder.create();
        Intrinsics.checkNotNullExpressionValue(dmtDialogCreate, "create(...)");
        dmtDialogCreate.showDefaultDialog();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final void initView() {
        String string;
        boolean z;
        Integer numValueOf;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("editInfo")) == null) {
            string = "";
        }
        this.f10673t = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            z = arguments2.getBoolean("is_half");
        } else {
            z = false;
        }
        this.h = z;
        Integer num = this.s;
        String nickname = null;
        Integer numValueOf2 = null;
        if (num != null && num.intValue() == 0) {
            this.q = 20;
            getMTitleBar().setTitle(getString(R.string.__res_0x7f113e91));
            TextView textView = (TextView) this.l.getValue();
            StringBuilder sb = StringBuilderCache.get();
            String str = this.f10673t;
            if (str != null) {
                numValueOf2 = Integer.valueOf(str.length());
            }
            sb.append(numValueOf2);
            sb.append('/');
            sb.append(this.q);
            textView.setText(StringBuilderCache.release(sb));
        } else {
            Integer num2 = this.s;
            if (num2 != null && num2.intValue() == 1) {
                this.q = 12;
                getMTitleBar().setTitle(getString(R.string.__res_0x7f113e96));
                TextView textView2 = (TextView) this.l.getValue();
                StringBuilder sb2 = StringBuilderCache.get();
                String str2 = this.f10673t;
                if (str2 != null) {
                    numValueOf = Integer.valueOf(str2.length());
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                sb2.append('/');
                sb2.append(this.q);
                textView2.setText(StringBuilderCache.release(sb2));
                ((TextView) this.o.getValue()).setText(getString(R.string.__res_0x7f114185));
                DmtEditText dmtEditTextZV = zV();
                User userLIZIZ = C0FQE.LIZIZ();
                if (userLIZIZ != null) {
                    nickname = userLIZIZ.getNickname();
                }
                dmtEditTextZV.setHint(nickname);
            }
        }
        zV().setText(this.f10673t);
        DmtEditText dmtEditTextZV2 = zV();
        String str3 = this.f10673t;
        Intrinsics.checkNotNull(str3);
        dmtEditTextZV2.setSelection(str3.length());
        String str4 = this.f10673t;
        if (str4 == null || str4.length() == 0) {
            ((ImImageView) this.f10672m.getValue()).setVisibility(8);
        }
        ViewGroup rightView = getMTitleBar().getRightView();
        if (rightView != null) {
            rightView.setEnabled(false);
        }
        ViewGroup rightView2 = getMTitleBar().getRightView();
        if (rightView2 != null) {
            rightView2.setAlpha(0.34f);
        }
        DmtStatusView dmtStatusViewAV = AV();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        dmtStatusViewAV.setBuilder(builderCreateDefaultBuilder);
        if (this.h) {
            getMTitleBar().LIZ();
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.g).get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.g.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment
    public final int uV(int i) {
        int bottom;
        if (((Number) this.r.getValue()).intValue() > 0) {
            bottom = ((Number) this.r.getValue()).intValue();
        } else {
            bottom = ((View) this.p.getValue()).getBottom() - ((View) this.l.getValue()).getBottom();
        }
        return (int) ((i + this.v) - bottom);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.detail.IMBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        getMTitleBar().setOnTitleBarClickListener(new InterfaceC1847080y3b() { // from class: X.0xjf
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
            public final void LIZIZ() {
                this.LIZ.onBackPressed();
            }

            @Override // X.InterfaceC1847080y3b
            public final void LIZ() {
                Integer num = this.LIZ.s;
                if (num != null && num.intValue() == 0) {
                    this.LIZ.BV();
                    return;
                }
                Integer num2 = this.LIZ.s;
                if (num2 == null || num2.intValue() != 1) {
                    return;
                }
                this.LIZ.CV();
            }
        });
        zV().addTextChangedListener(new TextWatcher() { // from class: X.05pn
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                boolean z;
                int length = 0;
                if (editable != null && editable.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    ((ImImageView) this.a.f10672m.getValue()).setVisibility(8);
                    Integer num = this.a.s;
                    if (num != null && num.intValue() == 0) {
                        ViewGroup rightView = this.a.getMTitleBar().getRightView();
                        if (rightView != null) {
                            rightView.setAlpha(0.34f);
                        }
                        ViewGroup rightView2 = this.a.getMTitleBar().getRightView();
                        if (rightView2 != null) {
                            rightView2.setEnabled(false);
                        }
                    } else {
                        Integer num2 = this.a.s;
                        if (num2 != null && num2.intValue() == 1) {
                            if (TextUtils.equals(editable, this.a.f10673t)) {
                                ViewGroup rightView3 = this.a.getMTitleBar().getRightView();
                                if (rightView3 != null) {
                                    rightView3.setAlpha(0.34f);
                                }
                                ViewGroup rightView4 = this.a.getMTitleBar().getRightView();
                                if (rightView4 != null) {
                                    rightView4.setEnabled(false);
                                }
                            } else {
                                ViewGroup rightView5 = this.a.getMTitleBar().getRightView();
                                if (rightView5 != null) {
                                    rightView5.setAlpha(1.0f);
                                }
                                ViewGroup rightView6 = this.a.getMTitleBar().getRightView();
                                if (rightView6 != null) {
                                    rightView6.setEnabled(true);
                                }
                            }
                        }
                    }
                } else if (TextUtils.equals(editable, this.a.f10673t)) {
                    ViewGroup rightView7 = this.a.getMTitleBar().getRightView();
                    if (rightView7 != null) {
                        rightView7.setAlpha(0.34f);
                    }
                    ViewGroup rightView8 = this.a.getMTitleBar().getRightView();
                    if (rightView8 != null) {
                        rightView8.setEnabled(false);
                    }
                    ((ImImageView) this.a.f10672m.getValue()).setVisibility(0);
                } else {
                    ViewGroup rightView9 = this.a.getMTitleBar().getRightView();
                    if (rightView9 != null) {
                        rightView9.setAlpha(1.0f);
                    }
                    ViewGroup rightView10 = this.a.getMTitleBar().getRightView();
                    if (rightView10 != null) {
                        rightView10.setEnabled(true);
                    }
                    ((ImImageView) this.a.f10672m.getValue()).setVisibility(0);
                }
                if (editable != null) {
                    length = editable.length();
                }
                EditGroupInfoFragment editGroupInfoFragment = this.a;
                int i = editGroupInfoFragment.q;
                if (length > i) {
                    length = i;
                }
                TextView textView = (TextView) editGroupInfoFragment.l.getValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(length);
                sb.append('/');
                sb.append(this.a.q);
                textView.setText(StringBuilderCache.release(sb));
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                EditGroupInfoFragment editGroupInfoFragment = this.a;
                DmtEditText dmtEditTextZV = editGroupInfoFragment.zV();
                int i4 = this.a.q;
                Editable text = dmtEditTextZV.getText();
                if (text.length() > i4) {
                    C1745020vOz.LIZJ(editGroupInfoFragment.getActivity(), editGroupInfoFragment.getString(R.string.__res_0x7f11417d, String.valueOf(i4)), 12);
                    int selectionEnd = Selection.getSelectionEnd(text);
                    String strSubstring = text.toString().substring(0, i4);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    dmtEditTextZV.setText(strSubstring);
                    Editable text2 = dmtEditTextZV.getText();
                    if (selectionEnd > text2.length()) {
                        selectionEnd = text2.length();
                    }
                    Selection.setSelection(text2, selectionEnd);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.f10672m.getValue(), new ACListenerS40S0100000_2(this, 2717));
        zV().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0xjg
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (keyEvent != null && keyEvent.getKeyCode() == 66) {
                    return true;
                }
                return false;
            }
        });
    }

    public EditGroupInfoFragment(C06SA c06sa, InterfaceC1834850xjs interfaceC1834850xjs) {
        super(c06sa, interfaceC1834850xjs);
        this.g = new LinkedHashMap();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 450));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 446));
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 451));
        this.f10672m = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 445));
        this.n = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 448));
        this.o = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 449));
        this.p = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 447));
        this.q = 20;
        this.r = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS867S0100000_36(this, 444));
        this.v = UIUtils.dip2Px(C1740710vI2.LIZJ(), 16.0f);
    }
}

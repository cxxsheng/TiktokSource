package com.ss.android.ugc.aweme.im.sdk.business.block;

import X.C1850450y92;
import X.C1858640yMF;
import X.InterfaceC1732920v5T;
import X.InterfaceC1850430y90;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ImProfileBlockPeopleFragment extends BottomSheetDialogFragment implements WeakHandler.IHandler, SceneInterface {
    public static final C1850450y92 Companion = new Object() { // from class: X.0y92
    };
    public Function0<Unit> blockCallback;
    public String blockTips;
    public String conversationId;
    public String enterFrom;
    public String enterMethod;
    public boolean isShowBlockReprotView;
    public String previousPage;
    public IMUser user;
    public final WeakHandler weakHandler;
    public WeakHandler.IHandler weakHandlerListener;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public boolean isShowBlockItSeeMeView = true;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/business/block/ImProfileBlockPeopleFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ImProfileBlockPeopleFragment";
    }

    public final WeakHandler.IHandler getWeakHandlerListener() {
        return this.weakHandlerListener;
    }

    public final WeakHandler getWeakHanler() {
        return this.weakHandler;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final String getEnterFrom() {
        String str = this.enterFrom;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterFrom");
            return null;
        }
        return str;
    }

    public ImProfileBlockPeopleFragment() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "ImProfileBlockPeopleFragment_<init>_weakHandler");
        this.weakHandler = weakHandler;
    }

    public final void setBlockView() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.k5z), new ACListenerS40S0100000_2(this, 2643));
    }

    public final void setBlockReportView() {
        if (this.isShowBlockReprotView) {
            _$_findCachedViewById(R.id.k6i).setVisibility(0);
            _$_findCachedViewById(R.id.k6h).setVisibility(8);
            _$_findCachedViewById(R.id.k6j).setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.k6j), new ACListenerS40S0100000_2(this, 2642));
        }
    }

    private final void initView() {
        boolean z;
        String str = this.blockTips;
        IMUser iMUser = null;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("blockTips");
            str = null;
        }
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.k6k);
            String str3 = this.blockTips;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("blockTips");
            } else {
                str2 = str3;
            }
            textView.setText(str2);
        } else {
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.k6k);
            InterfaceC1850430y90 profile = PlatformAbility.LIZIZ.getProfile();
            IMUser iMUser2 = this.user;
            if (iMUser2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("user");
            } else {
                iMUser = iMUser2;
            }
            textView2.setText(profile.LJIIIIZZ(iMUser, getContext()));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.k4__res_0x7f0a4b55), new ACListenerS40S0100000_2(this, 2640));
        setBlockView();
        setBlockItSeeMeView();
        setBlockReportView();
    }

    public final void setBlockItSeeMeView() {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getHostEnv().LJIIZILJ().getClass();
        if (!C1858640yMF.LJIIZILJ) {
            _$_findCachedViewById(R.id.k6h).setVisibility(8);
            _$_findCachedViewById(R.id.k6i).setVisibility(8);
            return;
        }
        if (!this.isShowBlockItSeeMeView) {
            _$_findCachedViewById(R.id.k6h).setVisibility(8);
            _$_findCachedViewById(R.id.k6i).setVisibility(8);
            return;
        }
        IMUser iMUser = this.user;
        IMUser iMUser2 = null;
        if (iMUser == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
            iMUser = null;
        }
        int userNotShow = iMUser.getUserNotShow();
        platformAbility.getProfile().LJJII();
        if (userNotShow == 1) {
            _$_findCachedViewById(R.id.k6h).setVisibility(0);
            _$_findCachedViewById(R.id.k6i).setVisibility(0);
            TextView textView = (TextView) _$_findCachedViewById(R.id.k6h);
            InterfaceC1732920v5T privacy = platformAbility.getPrivacy();
            IMUser.Companion companion = IMUser.Companion;
            IMUser iMUser3 = this.user;
            if (iMUser3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("user");
            } else {
                iMUser2 = iMUser3;
            }
            companion.getClass();
            textView.setText(privacy.LIZIZ(IMUser.Companion.LIZLLL(iMUser2)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.k6h), new ACListenerS40S0100000_2(this, 2641));
            return;
        }
        platformAbility.getProfile().LJJIJIL();
        if (userNotShow == 2) {
            _$_findCachedViewById(R.id.k6h).setVisibility(8);
            _$_findCachedViewById(R.id.k6i).setVisibility(8);
            return;
        }
        platformAbility.getProfile().LJJIIZ();
        if (userNotShow == 0) {
            _$_findCachedViewById(R.id.k6h).setVisibility(8);
            _$_findCachedViewById(R.id.k6i).setVisibility(8);
        } else {
            _$_findCachedViewById(R.id.k6h).setVisibility(8);
            _$_findCachedViewById(R.id.k6i).setVisibility(8);
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        WeakHandler.IHandler iHandler = this.weakHandlerListener;
        if (iHandler != null) {
            iHandler.handleMsg(message);
        }
    }

    public final void setBlockCallback(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.blockCallback = callback;
    }

    public final void setWeakHandlerListener(WeakHandler.IHandler pWeakHandlerListener) {
        Intrinsics.checkNotNullParameter(pWeakHandlerListener, "pWeakHandlerListener");
        this.weakHandlerListener = pWeakHandlerListener;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public BottomSheetDialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new BottomSheetDialog(context, R.style.__res_0x7f1208ef);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0189  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r13) {
        /*
            Method dump skipped, instructions count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.business.block.ImProfileBlockPeopleFragment.onClick(android.view.View):void");
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            Intrinsics.checkNotNull(arguments);
            Serializable serializable = arguments.getSerializable("user");
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
            this.user = (IMUser) serializable;
            Bundle arguments2 = getArguments();
            Intrinsics.checkNotNull(arguments2);
            String string = arguments2.getString("enter_from");
            String str = "";
            if (string == null) {
                string = "";
            }
            this.enterFrom = string;
            Bundle arguments3 = getArguments();
            Intrinsics.checkNotNull(arguments3);
            String string2 = arguments3.getString("enter_method");
            if (string2 == null) {
                string2 = "";
            }
            this.enterMethod = string2;
            Bundle arguments4 = getArguments();
            Intrinsics.checkNotNull(arguments4);
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            platformAbility.getBusinessCommon().LJIIL();
            String string3 = arguments4.getString("previous_page");
            if (string3 == null) {
                string3 = "";
            }
            this.previousPage = string3;
            Bundle arguments5 = getArguments();
            Intrinsics.checkNotNull(arguments5);
            platformAbility.getProfile().LJJIFFI();
            this.isShowBlockItSeeMeView = arguments5.getBoolean("is_show_block_it_see_me_view", true);
            Bundle arguments6 = getArguments();
            Intrinsics.checkNotNull(arguments6);
            this.isShowBlockReprotView = arguments6.getBoolean("im_block_fragment_show_report", false);
            Bundle arguments7 = getArguments();
            Intrinsics.checkNotNull(arguments7);
            String string4 = arguments7.getString("block_tips", "");
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            this.blockTips = string4;
            Bundle arguments8 = getArguments();
            Intrinsics.checkNotNull(arguments8);
            String string5 = arguments8.getString("conversation_id");
            if (string5 != null) {
                str = string5;
            }
            this.conversationId = str;
        }
        initView();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1838, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

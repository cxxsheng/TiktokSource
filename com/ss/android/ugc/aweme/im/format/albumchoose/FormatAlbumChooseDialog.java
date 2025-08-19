package com.ss.android.ugc.aweme.im.format.albumchoose;

import X.C1326210kVU;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1744080vNT;
import X.C1748690vUu;
import X.C1854550yFe;
import X.InterfaceC1357105Cs;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialog;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.im.platform.PlatformAbility;
import com.im.platform.aweme.ug.IShareAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.format.albumchoose.FormatAlbumChooseDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FormatAlbumChooseDialog extends BottomSheetDialogFragment {
    public static final C1326210kVU Companion = new Object() { // from class: X.0kVU
    };
    public BottomSheetBehavior<?> behavior;
    public final Lazy conversationId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 351));
    public FrameLayout flContainer;
    public View ivBack;
    public View mContentView;

    public final String getConversationId() {
        return (String) this.conversationId$delegate.getValue();
    }

    @JvmStatic
    public static final FormatAlbumChooseDialog newInstance(Bundle params) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        FormatAlbumChooseDialog formatAlbumChooseDialog = new FormatAlbumChooseDialog();
        formatAlbumChooseDialog.setArguments(params);
        return formatAlbumChooseDialog;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        final Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.05Jb
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                View viewFindViewById = dialogOnCreateDialog.findViewById(R.id.ehu);
                if (viewFindViewById != null) {
                    FormatAlbumChooseDialog formatAlbumChooseDialog = this;
                    BottomSheetBehavior<?> bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                    formatAlbumChooseDialog.behavior = bottomSheetBehaviorFrom;
                    if (bottomSheetBehaviorFrom != null) {
                        bottomSheetBehaviorFrom.setSkipCollapsed(true);
                    }
                    BottomSheetBehavior<?> bottomSheetBehavior = formatAlbumChooseDialog.behavior;
                    if (bottomSheetBehavior != null) {
                        bottomSheetBehavior.setState(3);
                    }
                }
                Window window = dialogOnCreateDialog.getWindow();
                if (window != null) {
                    window.setGravity(80);
                    window.getAttributes().gravity = 80;
                }
            }
        });
        return dialogOnCreateDialog;
    }

    private final void initView(View view) {
        ViewGroup.LayoutParams layoutParams;
        this.ivBack = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_back);
        this.flContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jp4);
        View view2 = this.ivBack;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 2561));
        }
        FrameLayout frameLayout = this.flContainer;
        if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null) {
            layoutParams.height = (int) (ScreenUtils.getScreenHeight() * 0.9d);
            FrameLayout frameLayout2 = this.flContainer;
            if (frameLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
            }
        }
    }

    public final void updateSharePackageShareId(String str, List<? extends SharePackage> list) {
        String shareId;
        String shareId2;
        if (list != null && !list.isEmpty()) {
            SessionInfo sessionInfoLJJIJ = C1854550yFe.LJJIJ(str);
            if (sessionInfoLJJIJ != null) {
                shareId = sessionInfoLJJIJ.getShareId();
            } else {
                shareId = null;
            }
            if (C1748690vUu.LIZ(shareId)) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    Bundle extras = ((SharePackage) it.next()).getExtras();
                    if (sessionInfoLJJIJ == null || (shareId2 = sessionInfoLJJIJ.getShareId()) == null) {
                        shareId2 = "";
                    }
                    extras.putString("share_id", shareId2);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        AppCompatDialog appCompatDialog;
        Context context;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if ((dialog instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialog) != null) {
            View viewFindViewById = appCompatDialog.findViewById(R.id.ehu);
            if (viewFindViewById != null && (context = getContext()) != null) {
                viewFindViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.transparent));
            }
            Bundle bundle2 = new Bundle();
            FormatAwemeChooseFragment formatAwemeChooseFragment = new FormatAwemeChooseFragment();
            formatAwemeChooseFragment.setArguments(bundle2);
            formatAwemeChooseFragment.e = new InterfaceC1357105Cs() { // from class: X.0kVT
                @Override // X.InterfaceC1357105Cs
                public final void LIZ(Aweme aweme) {
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    String conversationId = this.LIZ.getConversationId();
                    if (conversationId != null) {
                        this.LIZ.send(conversationId, aweme);
                    }
                    this.LIZ.dismissAllowingStateLoss();
                }
            };
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            fragmentTransactionBeginTransaction.add(R.id.jp4, formatAwemeChooseFragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    public final void send(final String str, Aweme aweme) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(aweme);
        final ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            it.next();
            IShareAbility share = PlatformAbility.LIZIZ.getShare();
            Context contextLIZJ = C1740710vI2.LIZJ();
            Intrinsics.checkNotNullExpressionValue(contextLIZJ, "app(...)");
            arrayList2.add(share.parseAweme(contextLIZJ, aweme, 1, "chat", "share_mine_video"));
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            C1744080vNT.LJI(this, it2.next(), LinkScene.MY_FAVORITE);
        }
        C1723450uqC.LIZ().LJIIIIZZ(str, new IRequestListener<Conversation>() { // from class: X.0uyR
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Conversation conversation) {
                Conversation conversation2 = conversation;
                if (conversation2 != null) {
                    this.a.updateSharePackageShareId(str, arrayList2);
                    C1754270vdu.LJFF().LJIIIIZZ(CollectionsKt__CollectionsJVMKt.listOf(C1748520vUd.LIZIZ(conversation2, "myFavoriteAweme")), arrayList2).subscribe();
                }
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1219, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.mContentView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

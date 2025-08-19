package com.ss.android.ugc.aweme.im.business.readedpage.bottom;

import X.C0QX0;
import X.C1707080uPn;
import X.C675840QWd;
import X.C676050QWy;
import X.C676220QXp;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes9.dex */
public final class HasReadLikeBottomDialog extends BottomSheetDialogFragment {
    public static Function0<? extends Observable<List<IMMember>>> loadingReadData;
    public static final C0QX0 Companion = new Object() { // from class: X.0QX0
    };
    public static List<C1707080uPn> likeItemList = new ArrayList();
    public static List<IMMember> readedItemList = new ArrayList();
    public static String FROM = "";
    public static String CONVERSATION_ID = "";

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        clean();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        EventBusWrapper.unregister(this);
    }

    private final void clean() {
        CONVERSATION_ID = "";
        likeItemList.clear();
        readedItemList.clear();
        loadingReadData = null;
    }

    public static final boolean onViewCreated$isReadListNotEmpty() {
        if ((!readedItemList.isEmpty()) || loadingReadData != null) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        EventBusWrapper.register(this);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public DetailInnerDialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new DetailInnerDialog(context, R.style.__res_0x7f1208cc);
    }

    @Subscribe
    public final void onMultiEmojiRemoveClick(C676220QXp multiEmojiRemoveEvent) {
        Intrinsics.checkNotNullParameter(multiEmojiRemoveEvent, "multiEmojiRemoveEvent");
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Fragment c675840QWd;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if ((!likeItemList.isEmpty()) && onViewCreated$isReadListNotEmpty()) {
            c675840QWd = new C676050QWy(FROM);
        } else if (likeItemList.isEmpty() && onViewCreated$isReadListNotEmpty()) {
            c675840QWd = new HaveReadItemFragment((Object) null);
        } else if (!likeItemList.isEmpty()) {
            c675840QWd = new C675840QWd(likeItemList, 2);
        } else {
            dismissAllowingStateLoss();
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.d0e, c675840QWd);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d16ab, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

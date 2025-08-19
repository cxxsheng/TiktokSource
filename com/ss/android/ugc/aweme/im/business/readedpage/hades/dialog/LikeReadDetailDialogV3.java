package com.ss.android.ugc.aweme.im.business.readedpage.hades.dialog;

import X.C1707080uPn;
import X.C675830QWc;
import X.C676010QWu;
import X.C676220QXp;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.readedpage.bottom.DetailInnerDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes9.dex */
public final class LikeReadDetailDialogV3 extends BottomSheetDialogFragment {
    public static Function0<? extends Observable<List<IMMember>>> loadingReadData;
    public String conversationId = "";
    public static final C675830QWc Companion = new Object() { // from class: X.0QWc
    };
    public static List<IMMember> readedItemList = new ArrayList();
    public static Map<String, ? extends List<? extends C1707080uPn>> likeItemMap = MapsKt__MapsKt.emptyMap();

    public final String getConversationId() {
        return this.conversationId;
    }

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
        readedItemList.clear();
        likeItemMap = MapsKt__MapsKt.emptyMap();
        loadingReadData = null;
    }

    public final void setConversationId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.conversationId = str;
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
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString("key_conversation_id", "")) != null) {
            str = string;
        }
        this.conversationId = str;
        C676010QWu c676010QWu = new C676010QWu();
        c676010QWu.setArguments(getArguments());
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.d0e, c676010QWu);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d16ac, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

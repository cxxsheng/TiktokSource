package com.bytedance.android.livesdk.urge;

import X.C21238617xF;
import X.InterfaceC647430PKw;
import X.InterfaceC946940adl;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public abstract class UrgeGiftPanel extends BottomSheetDialogFragment implements InterfaceC946940adl {
    public static final C21238617xF Companion = new Object() { // from class: X.17xF
    };
    public InterfaceC647430PKw callback;
    public boolean isPanelShowLogged;
    public boolean isRewarded;
    public final CompositeDisposable cd = new CompositeDisposable();
    public String title = "";
    public String userId = "0";
    public String toUserId = "0";
    public String toUserSecId = "";

    @Override // X.InterfaceC946940adl
    public UrgeGiftPanel asFragment() {
        return this;
    }

    public final InterfaceC647430PKw getCallback() {
        return this.callback;
    }

    public final CompositeDisposable getCd() {
        return this.cd;
    }

    public final boolean getIsReward() {
        return this.isRewarded;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getToUserId() {
        return this.toUserId;
    }

    public final String getToUserSecId() {
        return this.toUserSecId;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final boolean isPanelShowLogged() {
        return this.isPanelShowLogged;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // X.InterfaceC946940adl
    public /* bridge */ /* synthetic */ DialogFragment asFragment() {
        asFragment();
        return this;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.callback = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.cd.clear();
    }

    @Override // X.InterfaceC946940adl
    public void setIsRewarded(boolean z) {
        this.isRewarded = z;
    }

    public final void setPanelShowLogged(boolean z) {
        this.isPanelShowLogged = z;
    }

    @Override // X.InterfaceC946940adl
    public void setCallback(InterfaceC647430PKw callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
    }

    @Override // X.InterfaceC946940adl
    public void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
    }

    @Override // X.InterfaceC946940adl
    public void setToUserId(String toUserId) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        this.toUserId = toUserId;
    }

    @Override // X.InterfaceC946940adl
    public void setToUserSecId(String toUserSecId) {
        Intrinsics.checkNotNullParameter(toUserSecId, "toUserSecId");
        this.toUserSecId = toUserSecId;
    }

    @Override // X.InterfaceC946940adl
    public void setUserId(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.userId = userId;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        InterfaceC647430PKw interfaceC647430PKw = this.callback;
        if (interfaceC647430PKw != null) {
            interfaceC647430PKw.onCancel();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putString(MiPushMessage.KEY_TITLE, this.title);
        outState.putString("user_id", this.userId);
        outState.putString("to_user_id", this.toUserId);
        outState.putString("to_user_sec_id", this.toUserSecId);
        outState.putBoolean("is_rewarded", this.isRewarded);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f120bac);
        if (bundle != null && (string = bundle.getString(MiPushMessage.KEY_TITLE)) != null) {
            this.title = string;
        }
        UserIdCompat.Companion companion = UserIdCompat.Companion;
        this.userId = companion.readUidStrFromBundle(bundle, "user_id", "0");
        this.toUserId = companion.readUidStrFromBundle(bundle, "to_user_id", "0");
        if (bundle != null) {
            String string2 = bundle.getString("to_user_sec_id");
            if (string2 != null) {
                this.toUserSecId = string2;
            }
            this.isRewarded = bundle.getBoolean("is_rewarded");
        }
    }
}

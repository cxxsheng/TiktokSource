package com.minigame.merge.miniapp.business.permission;

import X.C491010J7g;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import com.bytedance.bdp.appbase.auth.constant.PrivacyScopeAuthorizeStatus;
import com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.PrivacyAgreementAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.callback.PrivacyScopeAuthorizeCallback;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class UserPrivacyAgreementServiceImpl extends UserPrivacyAgreementService {
    @Override // com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService
    public SpannableStringBuilder createDocketNumberSpan(BdpAppContext appContext, String str) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return null;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService
    public String getPrivacyAgreementName() {
        return "";
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService
    public boolean isUserAuthorize() {
        return false;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService
    public boolean needAuthorization() {
        return false;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService
    public void openAgreementActivity(Activity activity, String str) {
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService
    public void resetUserAuthorize() {
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService
    public void userAuthorize() {
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService
    public Set<Integer> getScopesInPrivacyAgreement() {
        return SetsKt__SetsKt.emptySet();
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService
    public PrivacyScopeAuthorizeStatus checkPrivacyDouyinOpenScopeAuthorizeStatus(Set<String> scopes) {
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        return PrivacyScopeAuthorizeStatus.DO_NOT_NEED_AUTHORIZE;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService
    public PrivacyScopeAuthorizeStatus checkPrivacyScopesAuthorizeStatus(List<Integer> scopes) {
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        return PrivacyScopeAuthorizeStatus.DO_NOT_NEED_AUTHORIZE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserPrivacyAgreementServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService
    public void tryShowOfficialPrivacyAuthorizeDialog(PrivacyAgreementAuthorizeCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.onGranted();
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService
    public SpannableStringBuilder createUserPrivacyCollectSpan(BdpAppContext appContext, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return C491010J7g.LIZ(appContext);
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService
    public void weakPrivacyScopeAuthorize(List<Integer> scopes, PrivacyScopeAuthorizeCallback callback) {
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.onSuccess();
    }
}

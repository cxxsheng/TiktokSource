package com.hihonor.android.app.admin;

import android.content.ComponentName;
import android.content.Context;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class DeviceEmailManager {
    public DeviceEmailManager() {
        throw new RuntimeException("Stub!");
    }

    public ArrayList<String> getAccountsBlockListAllowingAddition(ComponentName componentName) {
        throw new RuntimeException("Stub!");
    }

    public ArrayList<String> getAccountsBlockListAllowingDeletion(ComponentName componentName) {
        throw new RuntimeException("Stub!");
    }

    public ArrayList<String> getAccountsTrustListDisablingAddition(ComponentName componentName) {
        throw new RuntimeException("Stub!");
    }

    public ArrayList<String> getAccountsTrustListDisablingDeletion(ComponentName componentName) {
        throw new RuntimeException("Stub!");
    }

    public boolean isAppDataClearanceDisabled(Context context) {
        throw new RuntimeException("Stub!");
    }

    public boolean isPop3ImapDisabled(ComponentName componentName) {
        throw new RuntimeException("Stub!");
    }

    public boolean isAccountAdditionDisabled(ComponentName componentName) {
        throw new RuntimeException("Stub!");
    }

    public boolean isAccountDeletionDisabled(ComponentName componentName) {
        throw new RuntimeException("Stub!");
    }

    public void configEmailAccount(ComponentName componentName, EmailAccount emailAccount) {
        throw new RuntimeException("Stub!");
    }

    public void configExchangeAccount(ComponentName componentName, ExchangeAccount exchangeAccount) {
        throw new RuntimeException("Stub!");
    }

    public void configExchangeMailProvider(ComponentName componentName, HwMailProvider hwMailProvider) {
        throw new RuntimeException("Stub!");
    }

    public HwMailProvider getMailProviderForDomain(ComponentName componentName, String str) {
        throw new RuntimeException("Stub!");
    }

    public boolean isAccountAdditionDisabled(ComponentName componentName, String str) {
        throw new RuntimeException("Stub!");
    }

    public boolean isAccountDeletionDisabled(ComponentName componentName, String str) {
        throw new RuntimeException("Stub!");
    }

    public boolean setAccountAdditionDisabled(ComponentName componentName, boolean z) {
        throw new RuntimeException("Stub!");
    }

    public boolean setAccountDeletionDisabled(ComponentName componentName, boolean z) {
        throw new RuntimeException("Stub!");
    }

    public boolean setPop3ImapDisabled(ComponentName componentName, boolean z) {
        throw new RuntimeException("Stub!");
    }

    public boolean isAccountAddedByMDM(Context context, String str, int i) {
        throw new RuntimeException("Stub!");
    }

    public boolean isForceSMIMEMessages(Context context, String str, int i) {
        throw new RuntimeException("Stub!");
    }

    public boolean setEmailForwardingDisabled(ComponentName componentName, String str, boolean z) {
        throw new RuntimeException("Stub!");
    }

    public boolean setExceptionListForAccountAddition(ComponentName componentName, boolean z, ArrayList<String> arrayList) {
        throw new RuntimeException("Stub!");
    }

    public boolean setExceptionListForAccountDeletion(ComponentName componentName, boolean z, ArrayList<String> arrayList) {
        throw new RuntimeException("Stub!");
    }

    public boolean isAccountForceSync(Context context, String str, int i, int i2) {
        throw new RuntimeException("Stub!");
    }

    public boolean isForceSMIMECertificateAlias(Context context, String str, String str2, int i) {
        throw new RuntimeException("Stub!");
    }

    public boolean setForceSMIMECertificateAlias(ComponentName componentName, String str, String str2, int i) {
        throw new RuntimeException("Stub!");
    }

    public boolean setForceSMIMEMessages(ComponentName componentName, String str, boolean z, int i) {
        throw new RuntimeException("Stub!");
    }

    public void setAccountSync(Context context, String str, int i, int i2, int i3) {
        throw new RuntimeException("Stub!");
    }

    public boolean setForceRequiredSMIMEAndCertificateAlias(ComponentName componentName, String str, String str2, boolean z, int i) {
        throw new RuntimeException("Stub!");
    }
}

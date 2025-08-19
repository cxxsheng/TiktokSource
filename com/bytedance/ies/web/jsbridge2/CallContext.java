package com.bytedance.ies.web.jsbridge2;

import X.C1519610pXQ;
import X.C1520190pYM;
import X.InterfaceC1519640pXT;
import android.content.Context;
import android.view.View;

/* loaded from: classes26.dex */
public class CallContext {
    public String bizKey;
    public C1520190pYM callHandler;
    public Context context;
    public InterfaceC1519640pXT eventDelegate;
    public View hybridView;
    public boolean isAnnieXCall;
    public PermissionGroup permissionGroup;
    public String url;
    public boolean needCheckPermission = true;
    public C1519610pXQ securityContext = new C1519610pXQ();

    /* loaded from: classes3.dex */
    public enum HostType {
        PRIVATE,
        PROTECTED,
        PUBLIC
    }

    public Context getContext() {
        return this.context;
    }

    public HostType getHostType() {
        return HostType.PUBLIC;
    }

    public View getHybridView() {
        return this.hybridView;
    }

    public C1519610pXQ getSecurityContext() {
        return this.securityContext;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isAnnieXCall() {
        return this.isAnnieXCall;
    }

    public String getBizKey() {
        String str = this.bizKey;
        if (str != null && !str.isEmpty()) {
            return this.bizKey;
        }
        return "host";
    }

    public void setAnnieXCall(boolean z) {
        this.isAnnieXCall = z;
    }

    public void setBizKey(String str) {
        this.bizKey = str;
    }

    public void setContext(Context context) {
        this.context = context;
    }

    public void setContextDelegate(InterfaceC1519640pXT interfaceC1519640pXT) {
        this.eventDelegate = interfaceC1519640pXT;
    }

    public void setHybridView(View view) {
        this.hybridView = view;
    }

    public void setPermissionGroup(PermissionGroup permissionGroup) {
        this.permissionGroup = permissionGroup;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public <T> void sendJsEvent(String str, T t2) {
        InterfaceC1519640pXT interfaceC1519640pXT = this.eventDelegate;
        if (interfaceC1519640pXT != null) {
            interfaceC1519640pXT.onSendJsEvent(str, t2);
            return;
        }
        C1520190pYM c1520190pYM = this.callHandler;
        if (c1520190pYM == null) {
            return;
        }
        c1520190pYM.LJIIIIZZ.LJIIZILJ(str, t2);
    }
}

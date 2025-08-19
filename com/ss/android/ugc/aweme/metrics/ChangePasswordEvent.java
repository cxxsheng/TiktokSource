package com.ss.android.ugc.aweme.metrics;

import X.AbstractC20793016Ib;
import X.C8398039t;
import X.InterfaceC1992507kW;

/* loaded from: classes13.dex */
public class ChangePasswordEvent extends AbstractC20793016Ib {
    public ChangePasswordEvent() {
        super("change_password");
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        LJ("previous_page", "password_setting", c8398039t);
        LJ("enter_method", "click_button", c8398039t);
    }
}

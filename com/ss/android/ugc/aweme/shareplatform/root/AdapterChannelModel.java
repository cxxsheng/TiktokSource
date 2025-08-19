package com.ss.android.ugc.aweme.shareplatform.root;

import X.C1085200eEl;
import X.C1086610eH2;
import X.InterfaceC1081140e8D;
import X.InterfaceC1094210eTI;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class AdapterChannelModel extends ShareChannelModel {
    public final SheetAction u;
    public final InterfaceC1094210eTI v;
    public boolean w;

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1064730dhk
    public final void LJFF() {
        this.w = true;
    }

    public AdapterChannelModel() {
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ChannelItem> LJIILIIL() {
        return AdapterChannelItem.class;
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        if (!this.w) {
            return true;
        }
        InterfaceC1094210eTI interfaceC1094210eTI = this.v;
        if (interfaceC1094210eTI != null) {
            return interfaceC1094210eTI.isInstalled(UGFileUtilsKt.getContext());
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.C1HEQ getIcon() {
        /*
            r2 = this;
            boolean r0 = r2.w
            if (r0 == 0) goto L12
            X.0eTI r0 = r2.v
            if (r0 == 0) goto L1b
            int r1 = r0.LJIIJ()
        Lc:
            X.1HEQ r0 = new X.1HEQ
            r0.<init>(r1, r1)
            return r0
        L12:
            com.ss.android.ugc.aweme.sharer.ui.SheetAction r0 = r2.u
            if (r0 == 0) goto L1b
            int r1 = r0.iconId()
            goto Lc
        L1b:
            r1 = -1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shareplatform.root.AdapterChannelModel.getIcon():X.1HEQ");
    }

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        String strKey;
        String strKey2;
        String str = "";
        if (this.w) {
            InterfaceC1094210eTI interfaceC1094210eTI = this.v;
            if (interfaceC1094210eTI != null && (strKey2 = interfaceC1094210eTI.key()) != null) {
                str = strKey2;
            }
            return new C1086610eH2(str);
        }
        SheetAction sheetAction = this.u;
        if (sheetAction != null && (strKey = sheetAction.key()) != null) {
            str = strKey;
        }
        return new C1086610eH2(str);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public C1085200eEl LJIJJLI() {
        String strLabelText;
        String string = null;
        if (this.w) {
            InterfaceC1094210eTI interfaceC1094210eTI = this.v;
            if (interfaceC1094210eTI != null) {
                string = interfaceC1094210eTI.label();
            }
        } else {
            SheetAction sheetAction = this.u;
            if (sheetAction != null && (strLabelText = sheetAction.labelText()) != null && IMExtensionsKt.isNonNullOrEmpty(strLabelText)) {
                SheetAction sheetAction2 = this.u;
                if (sheetAction2 != null) {
                    string = sheetAction2.labelText();
                }
            } else {
                SheetAction sheetAction3 = this.u;
                if (sheetAction3 != null) {
                    string = UGFileUtilsKt.getContext().getString(sheetAction3.labelId());
                }
            }
        }
        if (string == null) {
            string = "";
        }
        return new C1085200eEl(string, "default");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdapterChannelModel(InterfaceC1094210eTI channel) {
        this();
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.w = true;
        this.v = channel;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdapterChannelModel(SheetAction action) {
        this();
        Intrinsics.checkNotNullParameter(action, "action");
        this.w = false;
        this.u = action;
    }
}

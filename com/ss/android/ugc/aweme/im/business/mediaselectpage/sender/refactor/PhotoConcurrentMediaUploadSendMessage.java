package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor;

import X.AbstractC1744630vOM;
import X.C1744610vOK;
import X.C1744650vOO;
import X.C1744760vOZ;
import X.C1744780vOb;
import X.C1848800y6N;
import X.InterfaceC1745080vP5;
import X.InterfaceC1745090vP6;
import X.InterfaceC558370LoO;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.action.PhotoMessageSenderAction;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.uploader.EncryptPhotoMediaFileUploader;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.media.ImMediaUploadCheckExp;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class PhotoConcurrentMediaUploadSendMessage extends AbstractC1744630vOM {
    @Override // X.InterfaceC1745050vP2
    public final InterfaceC1745090vP6 LIZ() {
        IMLog2.LJIIJ(IMModuleTag.NEW_IM_MEDIA_SEND, "getFileUpLoader start", null);
        if (this.LIZ.LIZ.LJIIJ) {
            return new C1744650vOO();
        }
        return new EncryptPhotoMediaFileUploader();
    }

    @Override // X.AbstractC1744630vOM
    public final InterfaceC558370LoO LJFF() {
        if (this.LIZ.LIZ.LJIIJ) {
            return new C1744780vOb(this);
        }
        return new C1744760vOZ(this);
    }

    @Override // X.InterfaceC1745050vP2
    public final InterfaceC1745080vP5 getAction() {
        IMLog2.LJIIJ(IMModuleTag.NEW_IM_MEDIA_SEND, "getAction start", null);
        return new PhotoMessageSenderAction(this.LIZ, new ALambdaS918S0100000_34(this, 689));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoConcurrentMediaUploadSendMessage(C1744610vOK uploadContext) {
        super(uploadContext);
        Intrinsics.checkNotNullParameter(uploadContext, "uploadContext");
    }

    public static void LJIIIIZZ(UrlModel urlModel) {
        EncryptUrlModel encryptUrlModel;
        String oid;
        String skey;
        String oid2;
        if (!((Boolean) ImMediaUploadCheckExp.LIZ.getValue()).booleanValue()) {
            return;
        }
        String oid3 = null;
        if (urlModel instanceof EncryptUrlModel) {
            encryptUrlModel = (EncryptUrlModel) urlModel;
            if (encryptUrlModel != null && (oid2 = encryptUrlModel.getOid()) != null && oid2.length() != 0) {
                return;
            }
        } else {
            encryptUrlModel = null;
        }
        String str = C1848800y6N.LIZ;
        if (encryptUrlModel != null) {
            oid = encryptUrlModel.getOid();
            skey = encryptUrlModel.getSkey();
            oid3 = encryptUrlModel.getOid();
        } else {
            oid = null;
            skey = null;
        }
        C1848800y6N.LLIIL("pic", skey, oid, oid3);
    }
}

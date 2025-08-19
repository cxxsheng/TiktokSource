package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment;

import X.InterfaceC1075250dyi;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import kotlin.jvm.internal.ALambdaS961S0100000_24;

/* loaded from: classes18.dex */
public final class PhotosCommentCloseMobDetector implements InterfaceC1075250dyi {
    public long a;
    public final InterfaceC1075250dyi b;

    @Override // X.InterfaceC1075250dyi
    public final void pause() {
        InterfaceC1075250dyi interfaceC1075250dyi = this.b;
        if (interfaceC1075250dyi != null) {
            interfaceC1075250dyi.pause();
        }
    }

    @Override // X.InterfaceC1075250dyi
    public final void start() {
        InterfaceC1075250dyi interfaceC1075250dyi = this.b;
        if (interfaceC1075250dyi != null) {
            interfaceC1075250dyi.start();
        }
    }

    public PhotosCommentCloseMobDetector() {
        CommentService.LIZ.getClass();
        this.b = CommentServiceImpl.LLLL().LLIIIILZ(new ALambdaS961S0100000_24(this, 3));
    }

    @Override // X.InterfaceC1075250dyi
    public final void LIZ(String str) {
        InterfaceC1075250dyi interfaceC1075250dyi = this.b;
        if (interfaceC1075250dyi != null) {
            interfaceC1075250dyi.LIZ("other_type");
        }
    }
}

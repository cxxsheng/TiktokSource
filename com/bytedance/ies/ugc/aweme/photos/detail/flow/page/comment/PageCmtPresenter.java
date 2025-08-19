package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment;

import X.AbstractC1071370dsS;
import X.C1071640dst;
import X.C1072200dtn;
import X.C1072210dto;
import X.InterfaceC1052840dOZ;
import X.InterfaceC1068150dnG;
import X.InterfaceC1072220dtp;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.event.PagePlayEvent;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.PageCmtPresenter;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class PageCmtPresenter extends AbstractC1071370dsS {
    public boolean j;
    public boolean k;
    public final OwnerViewModelLazy h = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071640dst.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 125), null);
    public final OwnerViewModelLazy i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1072200dtn.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 126), null);
    public final C1072210dto l = new InterfaceC1052840dOZ() { // from class: X.0dto
        @Override // X.InterfaceC1052840dOZ
        public final void h() {
        }

        @Override // X.InterfaceC1052840dOZ
        public final void seek(float f) {
        }

        @Override // X.InterfaceC1052840dOZ
        public final boolean LLIL() {
            if (!this.a.LJJIZ().c && !this.a.LJJIZ().e) {
                return false;
            }
            return true;
        }

        @Override // X.InterfaceC1052840dOZ
        public final boolean LLILLIZIL(C1053950dQM c1053950dQM) {
            boolean z;
            PageCmtPresenter pageCmtPresenter = this.a;
            if (pageCmtPresenter.j) {
                pageCmtPresenter.j = false;
                pageCmtPresenter.LJJJ(true);
                z = true;
            } else {
                z = false;
            }
            PageCmtPresenter pageCmtPresenter2 = this.a;
            if (pageCmtPresenter2.k) {
                pageCmtPresenter2.k = false;
                pageCmtPresenter2.LJJJI(true);
                return true;
            }
            return z;
        }

        @Override // X.InterfaceC1052840dOZ
        public final boolean B(C1053950dQM c1053950dQM) {
            boolean z;
            PageCmtPresenter pageCmtPresenter = this.a;
            pageCmtPresenter.j = pageCmtPresenter.LJJIZ().c;
            PageCmtPresenter pageCmtPresenter2 = this.a;
            pageCmtPresenter2.k = pageCmtPresenter2.LJJIZ().e;
            PageCmtPresenter pageCmtPresenter3 = this.a;
            if (pageCmtPresenter3.j) {
                pageCmtPresenter3.LJJJ(false);
                z = true;
            } else {
                z = false;
            }
            PageCmtPresenter pageCmtPresenter4 = this.a;
            if (pageCmtPresenter4.k) {
                pageCmtPresenter4.LJJJI(false);
                TrackerAttributionWrapper.LIZLLL("play_paused_by_comment", "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.PageCmtPresenter", "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.PageCmtPresenter$playerDelegate$1", "tryPauseVideoByComment", "(Lcom/ss/android/ugc/aweme/comment/param/api/ICommentHostAwemePlayerDelegate$Params;)Z", "0");
                return true;
            }
            return z;
        }
    };

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        LJJIZ().h = null;
    }

    public final C1072200dtn LJJIZ() {
        return (C1072200dtn) this.i.getValue();
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        LJJIZ().h = this.l;
        VideoCommentPageParam videoCommentPageParam = LJJIJL().getVideoCommentPageParam();
        if (videoCommentPageParam != null) {
            videoCommentPageParam.setCommentHostAwemePlayerDelegate(this.l);
        }
    }

    public final void LJJJ(boolean z) {
        String id;
        C1072200dtn c1072200dtnLJJIZ = LJJIZ();
        InterfaceC1072220dtp value = ((C1071640dst) this.h.getValue()).d.getValue();
        if (value != null && (id = value.getId()) != null) {
            PagePlayEvent pagePlayEvent = new PagePlayEvent(id, z, "cmt_input_panel");
            c1072200dtnLJJIZ.getClass();
            c1072200dtnLJJIZ.f.setValue(pagePlayEvent);
        }
    }

    public final void LJJJI(boolean z) {
        String id;
        C1072200dtn c1072200dtnLJJIZ = LJJIZ();
        InterfaceC1072220dtp value = ((C1071640dst) this.h.getValue()).d.getValue();
        if (value != null && (id = value.getId()) != null) {
            PagePlayEvent pagePlayEvent = new PagePlayEvent(id, z, "cmt_input_panel");
            c1072200dtnLJJIZ.getClass();
            c1072200dtnLJJIZ.g.setValue(pagePlayEvent);
        }
    }
}

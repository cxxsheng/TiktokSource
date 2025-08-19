package com.ss.android.ugc.aweme.snackbar_control;

import com.bytedance.dux.popupNotice.NoticeExtra;
import com.ss.android.ugc.MonsterSingleTon;

/* loaded from: classes50.dex */
public final class NoticeBizProxy implements INoticeBiz {
    public static final NoticeBizProxy INSTANCE = new NoticeBizProxy();
    public final /* synthetic */ INoticeBiz LIZ;

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public final NoticeExtra LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public final NoticeExtra LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public final NoticeExtra LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public final NoticeExtra LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public final NoticeExtra LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public final NoticeExtra LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public final NoticeExtra LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public final NoticeExtra LJII() {
        return this.LIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public final NoticeExtra LJIIIIZZ() {
        return this.LIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public final NoticeExtra LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public final NoticeExtra LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public final NoticeExtra LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public NoticeExtra getCREATIVE_DRAFT_RELEASE_SPACE() {
        return this.LIZ.getCREATIVE_DRAFT_RELEASE_SPACE();
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public NoticeExtra getCREATIVE_PUBLISH_CHECK() {
        return this.LIZ.getCREATIVE_PUBLISH_CHECK();
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public NoticeExtra getNOVEL_PLUGIN() {
        return this.LIZ.getNOVEL_PLUGIN();
    }

    public NoticeBizProxy() {
        INoticeBiz iNoticeBizLJIIL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INoticeBiz.class, false);
        if (serviceFromMap != null) {
            iNoticeBizLJIIL = (INoticeBiz) serviceFromMap;
        } else {
            iNoticeBizLJIIL = NoticeBizImpl.LJIIL();
        }
        this.LIZ = iNoticeBizLJIIL;
    }
}

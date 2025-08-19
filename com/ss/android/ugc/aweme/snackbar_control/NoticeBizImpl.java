package com.ss.android.ugc.aweme.snackbar_control;

import X.C19377710km;
import com.bytedance.dux.popupNotice.NoticeExtra;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;

/* loaded from: classes40.dex */
public final class NoticeBizImpl implements INoticeBiz {
    public static volatile NoticeBizImpl LIZ;

    public static NoticeBizImpl LJIIL() {
        if (LIZ == null) {
            synchronized (NoticeBizImpl.class) {
                if (LIZ == null) {
                    LIZ = new NoticeBizImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public final NoticeExtra LIZ() {
        return C19377710km.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public final NoticeExtra LIZIZ() {
        return new NoticeBiz() { // from class: X.19D6
        };
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public final NoticeExtra LIZJ() {
        return new NoticeBiz() { // from class: X.19DG
        };
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public final NoticeExtra LIZLLL() {
        return new NoticeBiz() { // from class: X.19D7
        };
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public final NoticeExtra LJ() {
        return new NoticeBiz() { // from class: X.19DJ
        };
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public final NoticeExtra LJFF() {
        return new NoticeBiz() { // from class: X.19DB
        };
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public final NoticeExtra LJI() {
        return new NoticeBiz() { // from class: X.19DD
        };
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public final NoticeExtra LJII() {
        return new NoticeBiz() { // from class: X.19DA
        };
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public final NoticeExtra LJIIIIZZ() {
        return new NoticeBiz() { // from class: X.19DE
        };
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public final NoticeExtra LJIIIZ() {
        return new NoticeBiz() { // from class: X.19DC
        };
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public final NoticeExtra LJIIJ() {
        return new NoticeBiz() { // from class: X.15xB
        };
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public final NoticeExtra LJIIJJI() {
        return new NoticeBiz() { // from class: X.19DH
        };
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public final NoticeExtra getCREATIVE_DRAFT_RELEASE_SPACE() {
        return new NoticeBiz() { // from class: X.19D8
        };
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public final NoticeExtra getCREATIVE_PUBLISH_CHECK() {
        return new NoticeBiz() { // from class: X.19D9
        };
    }

    @Override // com.ss.android.ugc.aweme.snackbar_control.INoticeBiz
    public final NoticeExtra getNOVEL_PLUGIN() {
        return NoticeBiz.NOVEL_PLUGIN.INSTANCE;
    }
}

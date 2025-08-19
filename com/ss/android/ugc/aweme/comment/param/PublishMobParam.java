package com.ss.android.ugc.aweme.comment.param;

import X.C1052020dNF;
import X.InterfaceC1051350dMA;
import com.ss.android.ugc.aweme.comment.model.CameraCommentContentType;
import com.ss.android.ugc.aweme.comment.model.CameraCommentInputStruct;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.ImageEditParams;
import com.ss.android.ugc.aweme.comment.model.ImageSource;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.PasteEditMethod;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes18.dex */
public final class PublishMobParam {
    public Long LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public Aweme LJ;
    public CommentRoot<?> LJFF;
    public Comment LJI;
    public VideoCommentPageParam LJII;
    public InterfaceC1051350dMA LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public int LJIJ;
    public String LJIJI;
    public String LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public boolean LJJ;
    public int LJJI;
    public int LJJIFFI;
    public String LJJII;
    public boolean LJJIII;
    public long LJJIIJ;
    public String LJJIIJZLJL;
    public String LJJIIZ;
    public String LJJIIZI;
    public int LJJIJIIJI;
    public String LJJIJIIJIL;
    public String LJJIJIL;
    public boolean LJJIJL;
    public int LJJIJLIJ;
    public boolean LJJIL;
    public CameraCommentInputStruct LJJIZ;
    public Integer LJJJ;
    public Integer LJJJI;
    public String LJJJIL;
    public String LJJJJ;
    public String LJJJJI;
    public String LJJJJIZL;
    public String LJJJJJ;
    public String LJJJJJL;
    public Integer LJJJJL;
    public int LJJJJLI;
    public int LJJJJLL;
    public String LJJJJZ;
    public int LJJJJZI;
    public boolean LJJJLIIL;
    public int LJJJLL;
    public ImageEditParams LJJJLZIJ;
    public boolean LJJJZ;
    public String LJJL;
    public String LJJLI;
    public boolean LJJLIIIIJ;
    public String LJJLIIIJ;
    public String LJJLIIIJILLIZJL;
    public String LJJLIIIJJI;
    public String LJJLIIIJJIZ;
    public Integer LJJLIIIJL;
    public String LJJLIIIJLJLI;
    public String LJJLIIIJLLLLLLLZ;
    public String LJJLIIJ;
    public String LJJLIL;
    public boolean LJJLJ;
    public String LJJLL;
    public Boolean LJJZZIII;
    public String LJL;
    public String LJLI;
    public boolean LJLIIIL;
    public boolean LJLIIL;
    public String LJLIL;
    public String LJLILLLLZI;
    public ImageSource LJLJI;
    public String LJLJJI;
    public Long LJLJJL;
    public String LJLJJLL;
    public boolean LJLJLLL;
    public boolean LJLL;
    public boolean LJLLI;
    public boolean LJLLILLLL;
    public boolean LJLLJ;
    public boolean LJLLL;
    public boolean LJIIIIZZ = true;
    public int LJIIIZ = 1;
    public String LJIILIIL = "list";
    public int LJIIZILJ = -1;
    public Long LJJIJ = 0L;
    public String LJJLJLI = "";
    public final Map<String, String> LJJZ = new LinkedHashMap();
    public String LJJZZI = "";
    public PasteEditMethod LJLJL = PasteEditMethod.NON_PASTE;
    public int LJLJLJ = -1;

    public final CommentRoot<?> LIZLLL() {
        return this.LJFF;
    }

    public final String LJIILL() {
        return this.LJJJJI;
    }

    public final Boolean LIZ() {
        boolean zIsFirstOpenByAuto;
        VideoCommentPageParam videoCommentPageParam = this.LJII;
        if (videoCommentPageParam != null) {
            zIsFirstOpenByAuto = videoCommentPageParam.isFirstOpenByAuto();
        } else {
            zIsFirstOpenByAuto = false;
        }
        return Boolean.valueOf(zIsFirstOpenByAuto);
    }

    public final Aweme LIZIZ() {
        Aweme aweme = this.LJ;
        if (aweme == null) {
            return C1052020dNF.LIZIZ(this.LJFF);
        }
        return aweme;
    }

    public final Boolean LIZJ() {
        boolean zIsCommentFromMe;
        VideoCommentPageParam videoCommentPageParam = this.LJII;
        if (videoCommentPageParam != null) {
            zIsCommentFromMe = videoCommentPageParam.isCommentFromMe();
        } else {
            zIsCommentFromMe = false;
        }
        return Boolean.valueOf(zIsCommentFromMe);
    }

    public final String LJ() {
        VideoCommentPageParam videoCommentPageParam = this.LJII;
        if (videoCommentPageParam != null) {
            return videoCommentPageParam.getCreationId();
        }
        return null;
    }

    public final Boolean LJI() {
        boolean zIsEnterFullScreen;
        VideoCommentPageParam videoCommentPageParam = this.LJII;
        if (videoCommentPageParam != null) {
            zIsEnterFullScreen = videoCommentPageParam.isEnterFullScreen();
        } else {
            zIsEnterFullScreen = false;
        }
        return Boolean.valueOf(zIsEnterFullScreen);
    }

    public final String LJII() {
        String str = this.LJJLIIIJ;
        if (str == null) {
            VideoCommentPageParam videoCommentPageParam = this.LJII;
            if (videoCommentPageParam != null) {
                return videoCommentPageParam.getEnterMethod();
            }
            return null;
        }
        return str;
    }

    public final Boolean LJIIIIZZ() {
        boolean zIsFanNumFiveThousands;
        VideoCommentPageParam videoCommentPageParam = this.LJII;
        if (videoCommentPageParam != null) {
            zIsFanNumFiveThousands = videoCommentPageParam.isFanNumFiveThousands();
        } else {
            zIsFanNumFiveThousands = false;
        }
        return Boolean.valueOf(zIsFanNumFiveThousands);
    }

    public final FeedLiveShareParams LJIIIZ() {
        VideoCommentPageParam videoCommentPageParam = this.LJII;
        if (videoCommentPageParam != null) {
            return videoCommentPageParam.getFeedLiveShareParams();
        }
        return null;
    }

    public final String LJIIJ() {
        String str = this.LJIILJJIL;
        if (str == null) {
            VideoCommentPageParam videoCommentPageParam = this.LJII;
            if (videoCommentPageParam != null) {
                return videoCommentPageParam.getFromPage();
            }
            return null;
        }
        return str;
    }

    public final String LJIILIIL() {
        String str = this.LJJLIIIJLLLLLLLZ;
        if (str == null) {
            VideoCommentPageParam videoCommentPageParam = this.LJII;
            if (videoCommentPageParam != null) {
                return videoCommentPageParam.getPreviousPage();
            }
            return null;
        }
        return str;
    }

    public final String LJIILJJIL() {
        String str = this.LJJLIIJ;
        if (str == null) {
            VideoCommentPageParam videoCommentPageParam = this.LJII;
            if (videoCommentPageParam != null) {
                return videoCommentPageParam.getPreviousPagePosition();
            }
            return null;
        }
        return str;
    }

    public final String LJIILLIIL() {
        VideoCommentPageParam videoCommentPageParam = this.LJII;
        if (videoCommentPageParam != null) {
            return videoCommentPageParam.getSearchId();
        }
        return null;
    }

    public final Boolean LJIJ() {
        boolean atVideo;
        VideoCommentPageParam videoCommentPageParam = this.LJII;
        if (videoCommentPageParam != null) {
            atVideo = videoCommentPageParam.getAtVideo();
        } else {
            atVideo = false;
        }
        return Boolean.valueOf(atVideo);
    }

    public final Integer LJIJJLI() {
        int iIsLongItem;
        VideoCommentPageParam videoCommentPageParam = this.LJII;
        if (videoCommentPageParam != null) {
            iIsLongItem = videoCommentPageParam.isLongItem();
        } else {
            iIsLongItem = 0;
        }
        return Integer.valueOf(iIsLongItem);
    }

    public final String LJFF() {
        String enterFrom;
        String str = this.LJIIJJI;
        if (str == null) {
            VideoCommentPageParam videoCommentPageParam = this.LJII;
            if (videoCommentPageParam == null || (enterFrom = videoCommentPageParam.getEnterFrom()) == null) {
                return "";
            }
            return enterFrom;
        }
        return str;
    }

    public final String LJIIL() {
        String enterFrom;
        String str = this.LJIIL;
        if (str == null) {
            VideoCommentPageParam videoCommentPageParam = this.LJII;
            if (videoCommentPageParam == null || (enterFrom = videoCommentPageParam.getEnterFrom()) == null) {
                return "";
            }
            return enterFrom;
        }
        return str;
    }

    public final String LJIIZILJ() {
        String searchParams;
        String str = this.LJL;
        if (str == null) {
            VideoCommentPageParam videoCommentPageParam = this.LJII;
            if (videoCommentPageParam == null || (searchParams = videoCommentPageParam.getSearchParams()) == null) {
                return "";
            }
            return searchParams;
        }
        return str;
    }

    public final Boolean LJIJI() {
        VideoCommentPageParam videoCommentPageParam = this.LJII;
        boolean z = false;
        if (videoCommentPageParam != null && videoCommentPageParam.isFirstVideoInLandscape()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public final Integer LJIJJ() {
        int iIsLandscapeStatus;
        Integer num = this.LJJLIIIJL;
        if (num == null) {
            VideoCommentPageParam videoCommentPageParam = this.LJII;
            if (videoCommentPageParam != null) {
                iIsLandscapeStatus = videoCommentPageParam.isLandscapeStatus();
            } else {
                iIsLandscapeStatus = 0;
            }
            return Integer.valueOf(iIsLandscapeStatus);
        }
        return num;
    }

    public final String LJIIJJI() {
        CameraCommentContentType cameraCommentContentTypeLIZLLL;
        CameraCommentInputStruct cameraCommentInputStruct = this.LJJIZ;
        CameraCommentContentType cameraCommentContentTypeLIZLLL2 = null;
        if (cameraCommentInputStruct != null) {
            cameraCommentContentTypeLIZLLL = cameraCommentInputStruct.LIZLLL();
        } else {
            cameraCommentContentTypeLIZLLL = null;
        }
        if (cameraCommentContentTypeLIZLLL != CameraCommentContentType.TYPE_SINGLE_VIDEO) {
            CameraCommentInputStruct cameraCommentInputStruct2 = this.LJJIZ;
            if (cameraCommentInputStruct2 != null) {
                cameraCommentContentTypeLIZLLL2 = cameraCommentInputStruct2.LIZLLL();
            }
            if (cameraCommentContentTypeLIZLLL2 != CameraCommentContentType.TYPE_SINGLE_IMAGE) {
                if (this.LJJIJLIJ <= 0 && !this.LJJIL) {
                    return "";
                }
                return "upload";
            }
            return "shoot";
        }
        return "shoot";
    }

    public final void setSearchParams(String str) {
        this.LJL = str;
    }

    public final void setTabName(String str) {
        this.LJJLIIIJLJLI = str;
    }
}

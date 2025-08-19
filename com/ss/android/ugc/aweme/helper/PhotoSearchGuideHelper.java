package com.ss.android.ugc.aweme.helper;

import X.C0JX0;
import X.C1163030gGI;
import X.C1164020gHt;
import X.C1164040gHv;
import X.C1164070gHy;
import X.C319710CYk;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.discover.absettings.SearchTarget15CompatExp;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS116S1300000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class PhotoSearchGuideHelper {
    public static long LJII;
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public C319710CYk LIZ;
    public DuxPopover LIZIZ;
    public ImageView LIZJ;
    public SearchEnterParam LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    public final C1164020gHt LIZ() {
        return (C1164020gHt) this.LJFF.getValue();
    }

    public PhotoSearchGuideHelper() {
        Set<String> set = C1164070gHy.LIZ;
        this.LIZ = C1164070gHy.LIZIZ;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(162));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(375));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(376));
    }

    public final boolean LIZIZ(FragmentActivity activity, SearchEnterParam searchEnterParam) {
        String enterSearchFrom;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (searchEnterParam == null) {
            return false;
        }
        this.LIZLLL = searchEnterParam;
        if (C1163030gGI.LIZ(searchEnterParam)) {
            this.LIZ = C1164040gHv.LIZIZ;
        }
        if (ABManager.getInstance().getIntValue(true, "photo_search_show_image_toast_enable", 31744, 0) != 1 || (enterSearchFrom = searchEnterParam.getEnterSearchFrom()) == null || !Intrinsics.areEqual(enterSearchFrom, "search_order_center")) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 33 && SearchTarget15CompatExp.LIZ()) {
            if (ContextCompat.checkSelfPermission(activity, "android.permission.READ_MEDIA_IMAGES") == -1) {
                return false;
            }
        } else if (ContextCompat.checkSelfPermission(activity, "android.permission.READ_EXTERNAL_STORAGE") == -1) {
            return false;
        }
        return true;
    }

    public final void LIZJ(FragmentActivity activity, String str, View anchorView) {
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(activity, "activity");
        ((C0JX0) this.LJ.getValue()).getAlbumPhotoMedia(1, 0, new ALambdaS116S1300000_26(this, anchorView, activity, str, 0));
    }
}

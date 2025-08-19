package com.ss.android.ugc.aweme.search.mute;

import android.app.Activity;
import android.content.res.Resources;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS905S0100000_21;

/* loaded from: classes22.dex */
public final class SearchMutePresenter {
    public static boolean LIZ() {
        return MuteModeService.LIZIZ.LIZIZ();
    }

    public final void LIZIZ(Activity activity) throws Resources.NotFoundException {
        String string;
        if (activity != null) {
            DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
            DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, NoticeBiz.SEARCH_MUTE.INSTANCE);
            if (LIZ()) {
                string = activity.getResources().getString(R.string.__res_0x7f117941);
            } else {
                string = activity.getResources().getString(R.string.__res_0x7f11793f);
            }
            builder.setLeftTitle(string);
            builder.setLeftIconAttrs(new ALambdaS905S0100000_21(this, 204));
            builder.setRightIconAttrs(new ALambdaS886S0100000_2(builder, 337));
            builder.setDuration(1000L);
            builder.build().show();
        }
    }
}

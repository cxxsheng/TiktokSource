package com.ss.android.ugc.aweme.mix.service;

import X.C0XWX;
import X.C1699030uCo;
import X.C357001Kb;
import X.C555070Lj4;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.mix.ext.MixDescExtensionKt;
import com.ss.android.ugc.aweme.mix.model.MixPageConfig;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes6.dex */
public final class MixInternalService implements IMixInternalService {
    public static volatile MixInternalService LIZ;

    public static MixInternalService LJIIIZ() {
        if (LIZ == null) {
            synchronized (MixInternalService.class) {
                if (LIZ == null) {
                    LIZ = new MixInternalService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.mix.service.IMixInternalService
    public final boolean LIZLLL() {
        return C357001Kb.LIZ;
    }

    public static IMixInternalService LJIIIIZZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMixInternalService.class, false);
        if (serviceFromMap != null) {
            return (IMixInternalService) serviceFromMap;
        }
        return LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.mix.service.IMixInternalService
    public final boolean LJI(Aweme aweme) {
        return MixDescExtensionKt.LIZLLL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.mix.service.IMixInternalService
    public final String LIZIZ(MixStruct mixStruct) {
        String playListInfo = null;
        if (mixStruct != null) {
            playListInfo = mixStruct.getPlayListInfo();
        }
        if (!StringUtilsKt.isNonNullOrEmpty(playListInfo) || playListInfo == null) {
            return "由抖音为你智能生成";
        }
        return playListInfo;
    }

    @Override // com.ss.android.ugc.aweme.mix.service.IMixInternalService
    public final void LJ(FragmentActivity fragmentActivity, MixStruct mixStruct) {
        C0XWX.LIZIZ(fragmentActivity, mixStruct);
    }

    @Override // com.ss.android.ugc.aweme.mix.service.IMixInternalService
    public final boolean LJFF(Aweme aweme, DuxTextView duxTextView) {
        boolean z = false;
        if (aweme != null && duxTextView != null) {
            SpannableStringBuilder spannableStringBuilderLIZIZ = MixDescExtensionKt.LIZIZ(aweme, duxTextView.getContext(), duxTextView.getText(), true, 20, C555070Lj4.LIZ(R.color.TextPrimary));
            if (spannableStringBuilderLIZIZ != null) {
                try {
                    duxTextView.setText(spannableStringBuilderLIZIZ);
                    duxTextView.setVisibility(0);
                    z = true;
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.ext2.mix13", "amixtitfodes1int1", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.catchException(e);
                }
            }
        }
        return z;
    }

    @Override // com.ss.android.ugc.aweme.mix.service.IMixInternalService
    public final boolean LIZ(Aweme aweme, TextView textView, boolean z) {
        return MixDescExtensionKt.LIZ(aweme, textView, z);
    }

    @Override // com.ss.android.ugc.aweme.mix.service.IMixInternalService
    public final SpannableStringBuilder LJII(Aweme aweme, Context context, String str, Integer num) {
        int iLIZ;
        if (num != null) {
            iLIZ = num.intValue();
        } else {
            iLIZ = C555070Lj4.LIZ(R.color.__res_0x7f060095);
        }
        return MixDescExtensionKt.LIZIZ(aweme, context, str, false, 14, iLIZ);
    }

    @Override // com.ss.android.ugc.aweme.mix.service.IMixInternalService
    public final void LIZJ(Context context, MixVideoParam mixVideoParam, Aweme aweme, List<? extends Aweme> list, MixPageConfig mixPageConfig) {
        C1699030uCo.LIZ(context, mixVideoParam, aweme, list, mixPageConfig, new LinkedHashMap());
    }
}

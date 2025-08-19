package com.ss.android.ugc.aweme.mix.util;

import X.C085600Dr;
import X.C1692760u2h;
import X.C1699130uCy;
import X.C817760Vvn;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.mix.service.IMixVipService;
import com.ss.ugc.aweme.MixVipInfoStruct;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MixVipService implements IMixVipService {
    public static volatile MixVipService LIZ;

    public static MixVipService LIZLLL() {
        if (LIZ == null) {
            synchronized (MixVipService.class) {
                if (LIZ == null) {
                    LIZ = new MixVipService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.mix.service.IMixVipService
    public final void LIZJ(View... tags) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        if (!C085600Dr.LIZ) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (View view : tags) {
            if (view != null && ViewExtensionsKt.isVisibile(view)) {
                arrayList.add(view);
            }
        }
        if (arrayList.size() > 1) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                View view2 = (View) it.next();
                if (view2 != null) {
                    ViewExtensionsKt.makeGone(view2);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.mix.service.IMixVipService
    public final void LIZ(DuxTextView duxTextView, MixStruct mixStruct) {
        if (!C085600Dr.LIZ) {
            return;
        }
        if (mixStruct != null && C1699130uCy.LJFF(mixStruct)) {
            if (duxTextView != null) {
                duxTextView.setText(C817760Vvn.LJFF(R.string.__res_0x7f115d97));
                duxTextView.setBackground(ContextCompat.getDrawable(duxTextView.getContext(), R.drawable.__res_0x7f081601));
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.__res_0x7f0608e6));
                ViewExtensionsKt.LJIIIIZZ(duxTextView);
                return;
            }
            return;
        }
        if (duxTextView == null) {
            return;
        }
        ViewExtensionsKt.makeGone(duxTextView);
    }

    @Override // com.ss.android.ugc.aweme.mix.service.IMixVipService
    public final void LIZIZ(TextView textView, MixStruct mixStruct, boolean z) {
        MixStruct.MixExtra extraData;
        MixVipInfoStruct mixVipInfoStruct;
        Integer vipCount;
        int i;
        int i2;
        if (!C085600Dr.LIZ) {
            return;
        }
        if (mixStruct != null && C1699130uCy.LJFF(mixStruct)) {
            MixVipInfoStruct mixVipInfoStruct2 = mixStruct.vipInfo;
            if (((mixVipInfoStruct2 != null && (vipCount = mixVipInfoStruct2.getVipCount()) != null) || ((extraData = mixStruct.getExtraData()) != null && (mixVipInfoStruct = extraData.vipInfo) != null && (vipCount = mixVipInfoStruct.getVipCount()) != null)) && vipCount.intValue() > 0) {
                int iIntValue = vipCount.intValue();
                if (textView != null) {
                    textView.setText(textView.getContext().getString(R.string.__res_0x7f115d98, Integer.valueOf(iIntValue)));
                    synchronized (C1692760u2h.LIZ()) {
                    }
                    textView.setTypeface(null);
                    Context context = textView.getContext();
                    if (z) {
                        i = R.drawable.__res_0x7f0848b7;
                    } else {
                        i = R.drawable.__res_0x7f081540;
                    }
                    textView.setBackground(ContextCompat.getDrawable(context, i));
                    Context context2 = textView.getContext();
                    if (z) {
                        i2 = R.color.__res_0x7f0613ea;
                    } else {
                        i2 = R.color.__res_0x7f0608e6;
                    }
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, i2));
                    ViewExtensionsKt.LJIIIIZZ(textView);
                    return;
                }
                return;
            }
            return;
        }
        if (textView == null) {
            return;
        }
        ViewExtensionsKt.makeGone(textView);
    }
}

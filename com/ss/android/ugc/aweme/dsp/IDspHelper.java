package com.ss.android.ugc.aweme.dsp;

import X.C14KG;
import X.C19548211Th;
import X.C2191701AjN;
import X.C2197541Asn;
import X.InterfaceC2188361Adz;
import X.InterfaceC2195991AqI;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.dsp.download.ClearDownloadCacheInitTask;
import com.ss.android.ugc.aweme.dsp.luna.DiversionDialogTechData;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.miniluna.idl.media.MediaResourceType;
import com.ss.android.ugc.aweme.minilunaplayer.views.infos.share.LunaShareDailyViewModel;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes42.dex */
public interface IDspHelper {
    void LIZ(boolean z);

    void LIZIZ(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, DiversionDialogTechData diversionDialogTechData, Boolean bool, int i, String str10);

    boolean LIZJ(Context context, C2197541Asn c2197541Asn, GuideUseLunaDialogScene guideUseLunaDialogScene, Function0<Unit> function0);

    void LIZLLL(Context context, String str, String str2, String str3, TabInfo tabInfo, ArrayList<MDMediaStruct> arrayList, DspParam dspParam, boolean z, String str4, MediaResourceType mediaResourceType, List<String> list);

    void LJ(FragmentActivity fragmentActivity, List list, C14KG c14kg, Function2 function2);

    ClearDownloadCacheInitTask LJFF();

    LunaShareDailyViewModel LJI(FragmentActivity fragmentActivity, String str, Bundle bundle);

    void LJII(Context context, String str, String str2, int i, C2191701AjN c2191701AjN);

    boolean LJIIIIZZ(List<C19548211Th> list);

    void LJIIIZ();

    void openDspPlayPage(Context context, String str, InterfaceC2195991AqI interfaceC2195991AqI, InterfaceC2188361Adz interfaceC2188361Adz, DspParam dspParam, boolean z);

    /* loaded from: classes15.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void openDspPlayPage$default(IDspHelper iDspHelper, Context context, String str, InterfaceC2195991AqI interfaceC2195991AqI, InterfaceC2188361Adz interfaceC2188361Adz, DspParam dspParam, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 16) != 0) {
                    dspParam = null;
                }
                if ((i & 32) != 0) {
                    z = false;
                }
                iDspHelper.openDspPlayPage(context, str, interfaceC2195991AqI, interfaceC2188361Adz, dspParam, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openDspPlayPage");
        }
    }
}

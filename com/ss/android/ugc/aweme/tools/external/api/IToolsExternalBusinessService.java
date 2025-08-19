package com.ss.android.ugc.aweme.tools.external.api;

import X.C0LAK;
import X.C1339500kqv;
import X.C1343360kx9;
import X.C1345010kzo;
import X.C1345970l1M;
import X.C1346300l1t;
import X.C1BMZ;
import X.C20671915o2;
import X.C542300L8n;
import X.C542390L8w;
import X.C545590LLe;
import X.C763260Tq5;
import X.C8268034t;
import X.C8269034u;
import X.C8270034v;
import X.InterfaceC20724115wS;
import X.InterfaceC21598119Xs;
import Y.AObjectS754S0100000_48;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.services.composer.IMainComposerService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.tools.external.anchor.imagefilter.ImageFilterFeedAnchor;
import com.ss.android.ugc.aweme.tools.external.duet.DuetWithMovieComposerHelper;
import com.ss.android.ugc.aweme.tools.external.forward.jsb.MAFeedJsbComponent;
import com.ss.android.ugc.aweme.tools.external.hometab.bottom.PublishButton;
import com.ss.android.ugc.aweme.tools.external.ma.MAToolsGroup;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes22.dex */
public interface IToolsExternalBusinessService {
    void LIZ();

    MAToolsGroup LIZIZ();

    String LIZJ(String str);

    C8269034u LIZLLL();

    void LJ(String str);

    C8270034v LJFF();

    void LJI(Context context);

    C8268034t LJII();

    void LJIIIIZZ(Context context, C763260Tq5 c763260Tq5, Function2<? super Context, ? super C763260Tq5, ? extends InterfaceC20724115wS> function2);

    C542390L8w LJIIIZ();

    Aweme LJIIJ(ShareVideoToStoryModel shareVideoToStoryModel);

    void LJIIJJI(Context context, Aweme aweme, AtomicBoolean atomicBoolean, VideoShareToDailyListener videoShareToDailyListener, String str, String str2, boolean z, C542300L8n c542300L8n);

    C1345010kzo LJIIL(Context context, int i, RecordConfig recordConfig);

    boolean LJIILIIL(View view);

    void LJIILJJIL(Activity activity, String str, IMainComposerService.IMainComposerDownloadCallback iMainComposerDownloadCallback);

    C1343360kx9 LJIILL(Context context, String str, String str2);

    Disposable LJIILLIIL(Activity activity, Aweme aweme);

    void LJIIZILJ(Context context, Aweme aweme, C0LAK c0lak, ShareVideoToStoryModel shareVideoToStoryModel, String str);

    ShareVideoToStoryModel LJIJ(Aweme aweme, String str, boolean z, String str2);

    boolean LJIJI(InterfaceC21598119Xs interfaceC21598119Xs);

    void LJIJJ(C1BMZ c1bmz);

    void LJIJJLI(Context context, ShareImageToStoryModel shareImageToStoryModel, AtomicBoolean atomicBoolean, VideoShareToDailyListener videoShareToDailyListener, String str, String str2, boolean z, C542300L8n c542300L8n);

    String LJIL();

    void LJJ(Context context, String str, AtomicBoolean atomicBoolean, C545590LLe c545590LLe, String str2, String str3, boolean z, C542300L8n c542300L8n);

    void LJJI(Context context, Bundle bundle);

    PublishButton LJJIFFI(Context context);

    C1345970l1M LJJII();

    MAFeedJsbComponent LJJIII();

    void LJJIIJ(FragmentActivity fragmentActivity, ShareVideoToStoryModel shareVideoToStoryModel, AtomicBoolean atomicBoolean, C20671915o2 c20671915o2, String str);

    void LJJIIJZLJL();

    ArrayList<String> LJJIIZ(Aweme aweme);

    String LJJIIZI(int i);

    boolean LJJIJ(Bitmap bitmap, String str);

    void LJJIJIIJI(Aweme aweme, Activity activity, Boolean bool, String str);

    void LJJIJIIJIL(Context context, ShareImageToStoryModel shareImageToStoryModel, VideoShareToDailyListener videoShareToDailyListener, boolean z, C542300L8n c542300L8n, Function1 function1);

    C1339500kqv LJJIJIL(Activity activity, Bundle bundle);

    DuetWithMovieComposerHelper LJJIJL();

    void LJJIJLIJ(Context context, ShareImageToStoryModel shareImageToStoryModel, VideoShareToDailyListener videoShareToDailyListener);

    float LJJIL();

    void LJJIZ();

    ImageFilterFeedAnchor LJJJ(ViewGroup viewGroup, Activity activity, String str);

    C1339500kqv LJJJI(Activity activity, Aweme aweme, FeedParam feedParam, Bundle bundle);

    boolean LJJJIL(Context context, Aweme aweme, int i, AtomicBoolean atomicBoolean, VideoShareToDailyListener videoShareToDailyListener, String str, String str2, boolean z, C542300L8n c542300L8n);

    QUIModule LJJJJ();

    void LJJJJI(int i, AObjectS754S0100000_48 aObjectS754S0100000_48);

    C1346300l1t LJJJJIZL();

    String LJJJJJ(Context context);

    ShareImageToStoryModel LJJJJJL(Aweme aweme, boolean z);

    void LJJJJL(Context context, C542300L8n c542300L8n, Aweme aweme, VideoShareToDailyListener videoShareToDailyListener, ShareVideoToStoryModel shareVideoToStoryModel, String str, Function1 function1, boolean z);

    void LJJJJLI();

    String LJJJJLL(Aweme aweme);

    boolean LJJJJZ();
}

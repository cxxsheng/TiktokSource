package com.ss.android.ugc.aweme.payment.api;

import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.payment.adcharge.PlayletDetailGuideUIConfig;
import kotlin.jvm.functions.Function0;

/* loaded from: classes28.dex */
public interface IPaymentUIService {
    QUIModule LIZ(View view, IDetailFeedContext iDetailFeedContext);

    boolean LIZIZ(VideoItemParams videoItemParams);

    QUIModule LIZJ();

    String LIZLLL();

    DialogFragment LJ(FragmentActivity fragmentActivity, PlayletDetailGuideUIConfig playletDetailGuideUIConfig, Function0 function0, Function0 function02);

    QUIModule LJFF();

    boolean LJI(String str);

    QUIModule LJII();

    QUIModule LJIIIIZZ(View view, View view2, int i);

    boolean LJIIIZ(FragmentActivity fragmentActivity);

    String LJIIJ();

    <T extends QUIModule> Class<T> LJIIJJI();

    void LJIIL(CustomizedUISeekBar customizedUISeekBar);

    QIPresenter LJIILIIL();

    QUIModule LJIILJJIL(View view, View view2);
}

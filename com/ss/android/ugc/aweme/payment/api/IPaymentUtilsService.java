package com.ss.android.ugc.aweme.payment.api;

import X.C1693620u45;
import X.InterfaceC1297420jl3;
import X.InterfaceC1672340tVl;
import X.InterfaceC2332408yF;
import android.app.Activity;
import android.content.Context;
import android.widget.SeekBar;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.payment.adcharge.PlayletDetailGuideResponse;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.playlet.api.CampaignAdExtra;
import com.ss.android.ugc.playerkit.model.MediaError;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes28.dex */
public interface IPaymentUtilsService {
    void LIZ(Aweme aweme, Object obj, boolean z, long j, long j2, int i, String str);

    void LIZIZ(Activity activity, Fragment fragment, boolean z);

    boolean LIZJ(String str);

    void LIZLLL(Aweme aweme, String str, String str2, String str3);

    int LJ(String str);

    void LJFF(Aweme aweme, String str, String str2, Map map);

    boolean LJI(Aweme aweme, MediaError mediaError);

    Object LJII(String str);

    void LJIIIIZZ(String str);

    Object LJIIIZ(String str);

    boolean LJIIJ(Object obj);

    void LJIIJJI(Aweme aweme, TicketEntrance ticketEntrance, VideoItemParams videoItemParams);

    int LJIIL(int i, Aweme aweme);

    boolean LJIILIIL();

    void LJIILJJIL(String str, InterfaceC2332408yF interfaceC2332408yF);

    InterfaceC1297420jl3 LJIILL(Aweme aweme, FeedParam feedParam, Context context);

    boolean LJIILLIIL(Context context, String str);

    void LJIIZILJ(String str, String str2);

    boolean LJIJ(Aweme aweme, String str);

    void LJIJI();

    void LJIJJ();

    boolean LJIJJLI();

    int LJIL(Aweme aweme, SeekBar seekBar, String str, QLiveData<Integer> qLiveData);

    JsEventSubscriber LJJ(C1693620u45 c1693620u45);

    InterfaceC1672340tVl LJJI(Fragment fragment, Object obj, Context context);

    boolean LJJIFFI(Aweme aweme);

    Observable<PlayletDetailGuideResponse> getPlayletDetailGuide(String str, String str2, long j, String str3, long j2, int i, CampaignAdExtra campaignAdExtra, long j3, int i2);
}

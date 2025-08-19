package com.ss.android.ugc.aweme.feed.service;

import X.InterfaceC1659530tB6;
import X.InterfaceC792450Uw4;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedAdapterService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import com.ss.android.ugc.aweme.shortvideo.model.DuetRecordShortcutConfig;
import io.reactivex.Observable;

/* loaded from: classes22.dex */
public interface IFeedComponentService {
    boolean LIZIZ();

    void LIZJ(DuetRecordShortcutConfig duetRecordShortcutConfig);

    void LIZLLL(String str);

    void LJ(String str);

    Observable<Integer> LJFF();

    void LJI(FragmentActivity fragmentActivity, HotSpotParam hotSpotParam);

    boolean LJII(int i, Context context, String str);

    IMovieRecordService LJIIIIZZ();

    void LJIIIZ(Context context, String str, FragmentManager fragmentManager);

    IFeedAdapterService LJIIJ();

    InterfaceC792450Uw4 LJIIJJI();

    AbsFeedComponent LJIIL(InterfaceC1659530tB6 interfaceC1659530tB6);

    IStickerRecordService LJIILIIL();

    boolean LJIILJJIL(Context context);

    void LJIILL(Context context, Aweme aweme);

    int getSpeedInKBps();

    void onFeedVideoEvent(int i, Aweme aweme);
}

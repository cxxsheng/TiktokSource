package com.ss.android.ugc.aweme.following.fans;

import X.C194730110j;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.following.fans.notice.FansToolsPublishedDialog;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes22.dex */
public interface IRelationFansToolsService {
    Map<String, String> LIZ(Map<String, String> map);

    Drawable LIZIZ(Context context);

    Observable<Boolean> LIZJ(FansToolsNoticeEntry fansToolsNoticeEntry);

    boolean LIZLLL(int i);

    void LJ();

    boolean LJFF();

    void LJI(FansToolsEntry fansToolsEntry, String str, String str2);

    boolean LJII(String str);

    List<QUIModule> LJIIIIZZ(String str);

    void LJIIIZ(int i);

    boolean LJIIJ();

    void LJIIJJI();

    C194730110j LJIIL();

    FansToolsPublishedDialog LJIILIIL(AbsActivity absActivity, Aweme aweme);

    void requestFansToolUserFlowInfo(Function1<? super Boolean, Unit> function1);
}

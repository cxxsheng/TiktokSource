package com.ss.android.ugc.aweme.im.service.service;

import X.AbstractC1838200xpH;
import X.C1056600dUd;
import X.C1087320eIB;
import X.C1087480eIR;
import X.C1837290xno;
import android.content.Context;
import com.bd.im.model.group.collect.CollectAction;
import com.bd.im.model.group.collect.CollectState;
import com.bd.im.model.group.sharedalbum.AlbumAction;
import com.bd.im.model.group.sharedalbum.AlbumState;
import com.bd.im.model.share.MobParams;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.cardentry.FansGroupCardEntryV2Service;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import com.ss.android.ugc.aweme.im.share.group.GroupLinkAction;
import com.ss.android.ugc.aweme.im.share.group.GroupNumAction;
import com.ss.android.ugc.aweme.share.improve.pkg.EmojiResourceSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes18.dex */
public interface IExternalGroupService extends IImGroupService {
    void LIZIZ(C1056600dUd c1056600dUd);

    void LJFF(List list, String str, ShareParams shareParams, Function1 function1);

    boolean LJIIJ(Conversation conversation);

    void LJIILIIL(Aweme aweme, CollectAction collectAction);

    GroupNumAction LJIJ(String str, String str2, String str3);

    void LJIJI(SharePackage sharePackage, IMError iMError);

    int LJIJJLI();

    boolean LJIL(Conversation conversation);

    void LJJI(String str, String str2);

    void LJJIFFI(Aweme aweme);

    boolean LJJII(Conversation conversation);

    AlbumState LJJIIJ(Aweme aweme);

    GroupLinkAction LJJIIJZLJL(String str, String str2);

    boolean LJJIJ(Aweme aweme);

    void LJJIJIIJI(Context context, ShareParams shareParams, CreateGroupParams createGroupParams, Function1<? super AbstractC1838200xpH, Unit> function1);

    CollectState LJJIJL(Aweme aweme);

    C1087480eIR LJJIL(String str, String str2, String str3, String str4, MobParams mobParams);

    C1087320eIB LJJIZ();

    void LJJJ(Aweme aweme, AlbumAction albumAction);

    FansGroupCardEntryV2Service LJJJI();

    boolean LJJJJ();

    void LJJJJI(Context context, String str, EmojiResourceSharePackage emojiResourceSharePackage);

    C1837290xno LJJJJLL();

    void LJJJJZ(Context context, com.bytedance.android.livehostapi.business.depend.share.ShareParams shareParams, List list);
}

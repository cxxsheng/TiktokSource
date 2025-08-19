package com.ss.android.ugc.aweme.im.share.api;

import X.InterfaceC1847200y3n;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;

/* loaded from: classes31.dex */
public interface IIMShareSLOService {
    void LIZ(boolean z, Integer num, SharePackage sharePackage, String str, Integer num2, List<? extends IMContact> list);

    void LIZIZ(Aweme aweme, String str, String str2);

    void LIZJ(int i, String str, boolean z, String str2, List<String> list, Boolean bool);

    void LIZLLL(int i, String str, String str2, int i2, Boolean bool);

    boolean LJ(String str);

    boolean LJFF(String str);

    InterfaceC1847200y3n LJI();

    boolean LJII(Integer num, BaseContent baseContent);

    boolean LJIIIIZZ(Exception exc, String str, FeedParam feedParam);

    void LJIIIZ(String str);

    IImShareCallback LJIIJ();

    void LJIIJJI(String str, String str2, String str3, Message message, Boolean bool, String str4, String str5);
}

package com.ss.android.ugc.aweme.im.service.service;

import X.C1733080v5j;
import X.C1739010vFI;
import X.C1739330vFo;
import X.InterfaceC1736700vBZ;
import X.InterfaceC558330LoK;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.similaremoji.EmojiDetailDialogNew;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.callbacks.ISimpleCallback;
import com.ss.android.ugc.aweme.im.service.model.ArtStyleSingle;
import com.ss.android.ugc.aweme.im.service.model.AwemeEmojiReplyResponse;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes29.dex */
public interface IImEmojiService {
    void LIZ();

    String LIZIZ();

    boolean LIZJ();

    void LIZLLL(Activity activity, Map map);

    Observable<String> LJ(String str);

    void LJFF(Activity activity, Bundle bundle);

    Observable<String> LJI(String str);

    void LJII(PhotoParam photoParam, InterfaceC558330LoK interfaceC558330LoK);

    void LJIIIIZZ(Context context, Aweme aweme, String str, String str2);

    void LJIIIZ(Context context);

    boolean LJIIJ(Aweme aweme);

    Observable<AwemeEmojiReplyResponse> LJIIJJI(C1733080v5j c1733080v5j);

    String LJIIL(String str);

    InterfaceC1736700vBZ LJIILIIL();

    boolean LJIILJJIL();

    Pair<Integer, Integer> LJIILL(int i, int i2, int i3);

    void LJIILLIIL(String str, boolean z);

    String LJIIZILJ(String str);

    Dialog LJIJ(EmojiDetailDialogNew emojiDetailDialogNew, LifecycleOwner lifecycleOwner);

    boolean LJIJI(String str);

    SharePackage LJIJJ(Emoji emoji, String str, int i, Bundle bundle);

    List<String> LJIJJLI(Message message);

    void LJIL(FragmentActivity fragmentActivity, C1739010vFI c1739010vFI, C1739330vFo c1739330vFo, Bundle bundle, FragmentManager fragmentManager);

    void addEmojis(List<? extends MediaModel> list, ISimpleCallback<Boolean> iSimpleCallback);

    List<ArtStyleSingle> getAIEmojiArtList();

    boolean hasReachLimit(String str);

    void openAIEmojiComposePage(Activity activity, Bundle bundle);
}

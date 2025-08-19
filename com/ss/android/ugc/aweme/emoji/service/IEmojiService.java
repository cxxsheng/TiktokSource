package com.ss.android.ugc.aweme.emoji.service;

import X.C1358905Dk;
import X.C1720340ulB;
import X.C1737480vCp;
import X.C1741000vIV;
import X.C1752580vbB;
import X.C1752590vbC;
import X.C2259671DPu;
import X.C390301Ww;
import X.C806502yi;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.collect.HashBiMap;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.pop.PopHelper;
import com.ss.android.ugc.aweme.emoji.interfaces.IEmojiChoosePanel;
import com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter;
import com.ss.android.ugc.aweme.emoji.model.AudioEmoji;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.similaremoji.EmojiDetailParams;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public interface IEmojiService {
    Bitmap LIZ(String str);

    void LIZIZ();

    boolean LIZJ(CharSequence charSequence, Map<String, Integer> map);

    void LIZLLL();

    LinkedHashMap<String, Integer> LJ(CharSequence charSequence);

    C1752580vbB LJFF(C1752590vbC c1752590vbC);

    void LJI();

    void LJII();

    void LJIIIIZZ();

    void LJIIIZ(Function1<? super List<? extends Emoji>, Unit> function1);

    boolean LJIIJ(String str);

    List<AudioEmoji> LJIIJJI();

    LinkedHashMap<String, String> LJIIL();

    boolean LJIILIIL(String str);

    void LJIILJJIL();

    void LJIILL();

    void LJIILLIIL();

    List<String> LJIIZILJ();

    boolean LJIJ();

    void LJIJI(LoadParams loadParams);

    List<String> LJIJJ();

    C2259671DPu LJIJJLI(int i, int i2, int i3, int i4);

    CharSequence LJIL(TextView textView, CharSequence charSequence);

    void LJJ(RemoteImageView remoteImageView, C1720340ulB c1720340ulB);

    void LJJI(String str);

    void LJJIFFI();

    void LJJII();

    List<String> LJJIII();

    String LJJIIJ(String str);

    void LJJIIJZLJL(C1737480vCp c1737480vCp, String str);

    List<BaseEmoji> LJJIIZ(Context context);

    void LJJIIZI();

    void LJJIJ();

    C1358905Dk LJJIJIIJI(int i, RecyclerView recyclerView, IBaseEmojiView iBaseEmojiView, View view, int i2, boolean z, boolean z2);

    SparseIntArray LJJIJIIJIL(CharSequence charSequence);

    PopHelper LJJIJIL(Context context);

    void LJJIJL(List list, boolean z);

    List<C1720340ulB> LJJIJLIJ();

    void LJJIL();

    Observable LJJIZ(String str);

    void LJJJ(Configuration configuration);

    boolean LJJJI();

    HashBiMap<String, String> LJJJIL();

    void LJJJJ(Emoji emoji);

    C1741000vIV ee();

    IEmojiChoosePanel getEmojiChoosePanel(int i, IBaseEmojiView iBaseEmojiView, ViewGroup viewGroup, EmojiChooseParams emojiChooseParams);

    ISmallEmojiService getSmallService();

    ISmallEmojiAdapter getSmartAdapter();

    boolean isPad();

    void preloadResources(boolean z);

    void showEmojiDetailDialog(EmojiDetailParams emojiDetailParams);

    Drawable tryGetTc21Emoji(Context context, String str);

    Observable<C806502yi> uploadEmoji(C390301Ww c390301Ww);
}

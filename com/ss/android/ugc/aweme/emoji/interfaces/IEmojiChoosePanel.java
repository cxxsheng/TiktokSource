package com.ss.android.ugc.aweme.emoji.interfaces;

import X.InterfaceC1733610v6a;
import X.InterfaceC1742080vKF;
import android.view.View;
import com.ss.android.ugc.aweme.emoji.base.IEmojiType;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public interface IEmojiChoosePanel extends InterfaceC1733610v6a {
    void LIZ();

    void LIZIZ(int i);

    void LIZJ();

    void LIZLLL(InterfaceC1742080vKF interfaceC1742080vKF);

    void LJ();

    void LJFF(boolean z);

    void LJI(Integer num, String str, String str2);

    void LJII();

    void LJIIIIZZ(boolean z, boolean z2);

    void LJIIIZ(String str);

    AbsEmoticonPage LJIIJ();

    JSONObject LJIIJJI();

    void LJIIL(int i, String str);

    void LJIILJJIL(Function1<? super IEmojiType, Unit> function1);

    View getView();

    void landingToTargetTab(int i, Function1<? super Boolean, Unit> function1);

    void onDestroy();

    void onInputTextChanged(boolean z);

    void onResume();

    void panelChangeStart(boolean z, EmojiExtParams emojiExtParams);

    void registerTabChangeListener(InterfaceC1742080vKF interfaceC1742080vKF);
}

package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import X.C547220LRl;
import X.C549840Lad;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatThemeBg;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes6.dex */
public final class ChatThemeSettingViewModel extends ViewModel {
    public static final List<Integer> f = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 3});
    public final UploadThemeBgUseCase a;
    public final BatchUrlListUseCase b;
    public final C549840Lad c;
    public final MutableLiveData<C547220LRl> d;
    public final MutableLiveData<Boolean> e;

    public final String Zk1() {
        String str;
        C547220LRl value = this.d.getValue();
        if (value == null || (str = value.LIZIZ) == null) {
            return "default";
        }
        return str;
    }

    public final List<ChatTheme> al1() {
        List<ChatTheme> listEmptyList;
        C547220LRl value = this.d.getValue();
        if (value == null || (listEmptyList = value.LIZ) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            ChatTheme.Companion.getClass();
            return CollectionsKt__CollectionsJVMKt.listOf(ChatTheme.DEFAULT_THEME);
        }
        return listEmptyList;
    }

    public final int getCurrentPosition() {
        String strZk1 = Zk1();
        Iterator<ChatTheme> it = al1().iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (Intrinsics.areEqual(it.next().getKey(), strZk1)) {
                if (i >= 0) {
                    return i;
                }
            } else {
                i++;
            }
        }
        return 0;
    }

    public final ChatTheme Yk1() {
        Object next;
        Object obj = null;
        if (al1().isEmpty()) {
            return null;
        }
        Iterator<T> it = al1().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((ChatTheme) next).getKey(), Zk1())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ChatTheme chatTheme = (ChatTheme) next;
        if (chatTheme == null) {
            Iterator<T> it2 = al1().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (Intrinsics.areEqual(((ChatTheme) next2).getKey(), "default")) {
                    obj = next2;
                    break;
                }
            }
            return (ChatTheme) obj;
        }
        return chatTheme;
    }

    public final void bl1(ChatThemeBg customBg) {
        Intrinsics.checkNotNullParameter(customBg, "customBg");
        ChatTheme chatThemeYk1 = Yk1();
        if (chatThemeYk1 != null) {
            chatThemeYk1.setCustomBg(customBg);
        }
        this.d.setValue(new C547220LRl(al1(), Zk1()));
    }

    public final void cl1(String themeId) {
        Object next;
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        Iterator<T> it = al1().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((ChatTheme) next).getKey(), themeId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ChatThemeSettingViewModel$onSelectedThemeChange$1((ChatTheme) next, this, themeId, null), 3, null);
    }

    public ChatThemeSettingViewModel(UploadThemeBgUseCase uploadThemeBgUseCase, BatchUrlListUseCase batchUrlListUseCase, C549840Lad setThemeUseCase) {
        Intrinsics.checkNotNullParameter(uploadThemeBgUseCase, "uploadThemeBgUseCase");
        Intrinsics.checkNotNullParameter(batchUrlListUseCase, "batchUrlListUseCase");
        Intrinsics.checkNotNullParameter(setThemeUseCase, "setThemeUseCase");
        this.a = uploadThemeBgUseCase;
        this.b = batchUrlListUseCase;
        this.c = setThemeUseCase;
        this.d = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00fd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object dl1(java.lang.String r24, boolean r25, com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme r26, kotlin.coroutines.Continuation<? super kotlin.Result<? extends com.ss.android.ugc.aweme.base.api.BaseResponse>> r27) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeSettingViewModel.dl1(java.lang.String, boolean, com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

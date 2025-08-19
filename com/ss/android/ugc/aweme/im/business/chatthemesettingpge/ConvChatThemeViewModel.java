package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import X.C0LVI;
import X.C0LYA;
import X.C548800LXn;
import X.C548820LXp;
import X.C549840Lad;
import X.C553500LgX;
import X.C553540Lgb;
import X.C558160Lo3;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceSettings;
import com.ss.android.ugc.aweme.im.abtest.IMIsExistBgV1Exp;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatThemeBg;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes6.dex */
public final class ConvChatThemeViewModel extends ViewModel {
    public final ConvChatThemeBusiness a;
    public final C549840Lad b;
    public final MutableLiveData<Integer> c;
    public final MutableSharedFlow<C0LVI> d;
    public final StateFlow<C553500LgX> e;
    public boolean f;

    public ConvChatThemeViewModel(ConvChatThemeBusiness convChatThemeBusiness, C549840Lad setThemeUseCase) {
        SharingStarted sharingStartedWhileSubscribed$default;
        Intrinsics.checkNotNullParameter(convChatThemeBusiness, "convChatThemeBusiness");
        Intrinsics.checkNotNullParameter(setThemeUseCase, "setThemeUseCase");
        this.a = convChatThemeBusiness;
        this.b = setThemeUseCase;
        this.c = new MutableLiveData<>();
        MutableSharedFlow<C0LVI> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_OLDEST, 1, null);
        this.d = mutableSharedFlowMutableSharedFlow$default;
        Flow flow = FlowKt.flow(new ConvChatThemeViewModel$special$$inlined$transform$2(FlowKt.flow(new ConvChatThemeViewModel$special$$inlined$transform$1(mutableSharedFlowMutableSharedFlow$default, null, this)), null, this));
        CoroutineScope viewModelScope = ViewModelKt.getViewModelScope(this);
        if (IMIsExistBgV1Exp.LIZ()) {
            sharingStartedWhileSubscribed$default = SharingStarted.Companion.getEagerly();
        } else {
            sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 0L, 3, null);
        }
        this.e = FlowKt.stateIn(flow, viewModelScope, sharingStartedWhileSubscribed$default, C553500LgX.LIZJ);
    }

    public final void bl1(Conversation conversation, String from) {
        ChatThemeBg chatThemeBg;
        Intrinsics.checkNotNullParameter(from, "from");
        if (conversation == null) {
            return;
        }
        C558160Lo3 c558160Lo3LJ = C553540Lgb.LJ(conversation);
        if (c558160Lo3LJ != null) {
            chatThemeBg = new ChatThemeBg(c558160Lo3LJ.LIZIZ(), c558160Lo3LJ.LIZJ(), c558160Lo3LJ.LIZ(), null);
        } else {
            chatThemeBg = null;
        }
        ChatTheme chatThemeLIZ = C548820LXp.LIZ(C0LYA.a, conversation);
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_THEME;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("customBg ");
        sb.append(chatThemeBg);
        sb.append(" usingTheme ");
        sb.append(chatThemeLIZ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (chatThemeBg == null && Intrinsics.areEqual(from, "bg_only")) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ConvChatThemeViewModel$setThemeForCompat$1(this, conversation, chatThemeBg, chatThemeLIZ, from, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object al1(com.bytedance.im.core.model.Conversation r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel.al1(com.bytedance.im.core.model.Conversation, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object Yk1(Conversation conversation, C548800LXn c548800LXn, Continuation<? super Unit> continuation) {
        int iIntValue;
        Integer themeVersion;
        ChatTheme chatThemeLIZ = C548820LXp.LIZ(C0LYA.a, conversation);
        IMLog2.LIZ(IMModuleTag.CHAT_THEME, "emit cache data", null);
        if (chatThemeLIZ != null && (themeVersion = chatThemeLIZ.getThemeVersion()) != null) {
            iIntValue = themeVersion.intValue();
        } else {
            iIntValue = Integer.MIN_VALUE;
        }
        Object objEmit = this.d.emit(new C0LVI(c548800LXn.LIZIZ(), iIntValue, true, null), continuation);
        if (objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objEmit;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Zk1(com.bytedance.im.core.model.Conversation r15, java.lang.Integer r16, kotlin.coroutines.Continuation<? super kotlin.Unit> r17) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ConvChatThemeViewModel.Zk1(com.bytedance.im.core.model.Conversation, java.lang.Integer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void cl1(ConvChatThemeViewModel convChatThemeViewModel, Conversation conversation, ChatTheme chatTheme, int i) {
        String from;
        if ((i & 2) != 0) {
            chatTheme = null;
        }
        if ((i & 4) != 0) {
            from = "";
        } else {
            from = null;
        }
        convChatThemeViewModel.getClass();
        Intrinsics.checkNotNullParameter(from, "from");
        if (!IMChatThemeEntranceSettings.LIZ() || conversation == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(convChatThemeViewModel), null, null, new ConvChatThemeViewModel$updateThemeCacheOnlyAtInfoOtherAndFetchUrlModel$1(convChatThemeViewModel, conversation, chatTheme, null), 3, null);
    }
}

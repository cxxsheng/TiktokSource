package kotlin.jvm.internal;

import X.C0UN1;
import X.C0X8N;
import X.C0X9C;
import X.C829180WXx;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuBlockingWordsListPortraitPanel;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListItemViewHolderLight;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes14.dex */
public class ALambdaS339S0300000_20 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS339S0300000_20 aLambdaS339S0300000_20, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((DialogFragment) obj2, "<unused var>");
        DanmakuListItemViewHolderLight danmakuListItemViewHolderLight = (DanmakuListItemViewHolderLight) aLambdaS339S0300000_20.l2;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS339S0300000_20.l0;
        DanmakuStruct danmakuStruct = (DanmakuStruct) aLambdaS339S0300000_20.l1;
        if (AccountProxyService.userService().isLogin()) {
            danmakuListItemViewHolderLight.m2().g.postValue(danmakuStruct);
        } else {
            String str = danmakuListItemViewHolderLight.m2().j;
            if (str == null) {
                str = "";
            }
            AccountProxyService.showLogin(fragmentActivity, str, "click", null);
            danmakuListItemViewHolderLight.m2().h.postValue(Unit.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS339S0300000_20 aLambdaS339S0300000_20, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((DialogFragment) obj2, "<unused var>");
        DanmakuListItemViewHolderLight danmakuListItemViewHolderLight = (DanmakuListItemViewHolderLight) aLambdaS339S0300000_20.l2;
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS339S0300000_20.l0;
        DanmakuStruct danmakuStruct = (DanmakuStruct) aLambdaS339S0300000_20.l1;
        if (AccountProxyService.userService().isLogin()) {
            danmakuListItemViewHolderLight.m2().f.postValue(danmakuStruct);
        } else {
            String str = danmakuListItemViewHolderLight.m2().j;
            if (str == null) {
                str = "";
            }
            AccountProxyService.showLogin(fragmentActivity, str, "click", null);
            danmakuListItemViewHolderLight.m2().h.postValue(Unit.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS339S0300000_20 aLambdaS339S0300000_20, Object obj, Object obj2) {
        Object obj3 = obj2;
        String text = (String) obj;
        Intrinsics.checkNotNullParameter(text, "text");
        if (!(obj3 instanceof C0X8N)) {
            obj3 = null;
        }
        boolean z = false;
        if (obj3 != null) {
            C0X8N c0x8n = (C0X8N) aLambdaS339S0300000_20.l0;
            DanmakuBlockingWordsListPortraitPanel danmakuBlockingWordsListPortraitPanel = (DanmakuBlockingWordsListPortraitPanel) aLambdaS339S0300000_20.l2;
            C0X9C c0x9c = (C0X9C) aLambdaS339S0300000_20.l1;
            int i = C0UN1.LIZ[c0x8n.LIZ.ordinal()];
            boolean z2 = true;
            if (i != 1) {
                if (i == 2 && !Intrinsics.areEqual(text, c0x9c.LIZIZ)) {
                    Iterator<T> it = danmakuBlockingWordsListPortraitPanel.getDanConfig().LJIIL.LIZIZ.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(next, text)) {
                            if (next != null) {
                                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "这个屏蔽词已经添加过了", null, null, 0, false, null, false, 252, null);
                            }
                        }
                    }
                }
            } else {
                Iterator<T> it2 = danmakuBlockingWordsListPortraitPanel.getDanConfig().LJIIL.LIZIZ.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (Intrinsics.areEqual(next2, text)) {
                        if (next2 != null) {
                            z2 = false;
                            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "这个屏蔽词已经添加过了", null, null, 0, false, null, false, 252, null);
                        }
                    }
                }
                Aweme aweme = c0x9c.LIZ;
                if (aweme != null) {
                    C829180WXx.LIZ("add_danmaku_blocked_word", danmakuBlockingWordsListPortraitPanel.enterFrom, false, aweme, new ALambdaS71S1000000_20(text, 7));
                }
            }
            z = z2;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS339S0300000_20(DanmakuListItemViewHolderLight danmakuListItemViewHolderLight, FragmentActivity fragmentActivity, DanmakuStruct danmakuStruct, int i) {
        super(2);
        this.$t = i;
        this.l2 = danmakuListItemViewHolderLight;
        this.l0 = fragmentActivity;
        this.l1 = danmakuStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS339S0300000_20(C0X8N c0x8n, DanmakuBlockingWordsListPortraitPanel danmakuBlockingWordsListPortraitPanel, C0X9C c0x9c, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0x8n;
        this.l2 = danmakuBlockingWordsListPortraitPanel;
        this.l1 = c0x9c;
    }
}

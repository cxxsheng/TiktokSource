package com.ss.android.ugc.aweme.im.sdk.service;

import X.C1451405fR;
import X.C1726060uuP;
import X.C1733080v5j;
import X.C1737170vCK;
import X.C1737180vCL;
import X.C1737240vCR;
import X.C1737610vD2;
import X.C1739010vFI;
import X.C1739020vFJ;
import X.C1739330vFo;
import X.C1743530vMa;
import X.C1744740vOX;
import X.C1754270vdu;
import X.C1841940xvJ;
import X.C960070ayw;
import X.InterfaceC1734870v8c;
import X.InterfaceC1736700vBZ;
import X.InterfaceC558330LoK;
import Y.AConsumerS121S0100000_34;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.bean.DanmuEmoji;
import com.ss.android.ugc.aweme.emoji.elfemoji.ElfEmojiDataManager;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.experiment.EmojiXEmojiSetting;
import com.ss.android.ugc.aweme.emoji.model.CloneXEmoji;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.similaremoji.EmojiDetailDialogNew;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.business.chat.feature.searchemoji.DiscoverEmoticonFragment;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager;
import com.ss.android.ugc.aweme.im.compatible.ChatRoomExternalServiceImpl;
import com.ss.android.ugc.aweme.im.external.IChatRoomExternalService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImDiskOptimize;
import com.ss.android.ugc.aweme.im.sdk.chat.danmuemoji.DanmuEmojiResManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CloneXEmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StickerEmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.AIEmojiConf;
import com.ss.android.ugc.aweme.im.service.callbacks.ISimpleCallback;
import com.ss.android.ugc.aweme.im.service.model.ArtStyleSingle;
import com.ss.android.ugc.aweme.im.service.model.AwemeEmojiReplyResponse;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.service.IImEmojiService;
import com.ss.android.ugc.aweme.im.service.sub.xrtc.XrInteractiveProviderImpl;
import com.ss.android.ugc.aweme.im.utils.awemereplay.AwemeFastEmojiDataManager;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes29.dex */
public final class ImEmojiService implements IImEmojiService {
    public final IChatRoomExternalService LIZ = ChatRoomExternalServiceImpl.LIZIZ();

    @Override // com.ss.android.ugc.aweme.im.service.service.IImEmojiService
    public final void LIZ() {
        StrategyConfigManager.LJIJI(null, true, false);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImEmojiService
    public final boolean LJIILJJIL() {
        return this.LIZ.LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImEmojiService
    public final boolean LIZJ() {
        EmojiServiceProxy.get().LJJIL();
        return C1737240vCR.LIZ.LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImEmojiService
    public final InterfaceC1736700vBZ LJIILIIL() {
        XrInteractiveProviderImpl xrInteractiveProviderImplLJIILIIL = this.LIZ.LJIILIIL();
        Intrinsics.checkNotNullExpressionValue(xrInteractiveProviderImplLJIILIIL, "getInteractiveManager(...)");
        return xrInteractiveProviderImplLJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImEmojiService
    public final List<ArtStyleSingle> getAIEmojiArtList() {
        AIEmojiConf aIEmojiConf;
        List<ArtStyleSingle> listLIZ;
        IBusinessData iBusinessDataLJLIIL = C1754270vdu.LIZIZ().LJLIIL(null, "ai_emoji_style_conf_v2");
        if ((iBusinessDataLJLIIL instanceof AIEmojiConf) && (aIEmojiConf = (AIEmojiConf) iBusinessDataLJLIIL) != null && (listLIZ = aIEmojiConf.LIZ()) != null) {
            return listLIZ;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImEmojiService
    public final String LIZIZ() {
        DanmuEmoji danmuEmoji;
        String favoriteIcon;
        IBusinessData iBusinessDataLJLIIL = C1754270vdu.LIZIZ().LJLIIL(null, "danmaku_emoji");
        if (!(iBusinessDataLJLIIL instanceof DanmuEmoji) || (danmuEmoji = (DanmuEmoji) iBusinessDataLJLIIL) == null || (favoriteIcon = danmuEmoji.getFavoriteIcon()) == null || favoriteIcon.length() <= 0) {
            return null;
        }
        return favoriteIcon;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImEmojiService
    public final boolean LJIIJ(Aweme aweme) {
        return this.LIZ.LJIIJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImEmojiService
    public final Observable<String> LJ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return C1754270vdu.LIZIZ().LJ(path);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImEmojiService
    public final Observable<String> LJI(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return C1754270vdu.LIZIZ().LJI(path);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImEmojiService
    public final Observable<AwemeEmojiReplyResponse> LJIIJJI(C1733080v5j request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return AwemeFastEmojiDataManager.LIZIZ(request);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImEmojiService
    public final String LJIIZILJ(String str) {
        DanmuEmojiResManager.LIZ.getClass();
        return DanmuEmojiResManager.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImEmojiService
    public final String LJIIL(String str) {
        EmojiServiceProxy.get().LJJIL();
        return C1737240vCR.LIZ.LJIIIIZZ(str, ABImDiskOptimize.LIZIZ, true);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImEmojiService
    public final boolean LJIJI(String str) {
        EmojiServiceProxy.get().LJJIL();
        if (C1737240vCR.LIZ.LJI(str, false) == null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImEmojiService
    public final boolean hasReachLimit(String artId) {
        Intrinsics.checkNotNullParameter(artId, "artId");
        EmojiServiceProxy.get().LIZIZ();
        return C1739020vFJ.LIZ.LIZIZ(artId);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImEmojiService
    public final void LJIIIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strLJIIIIZZ = EmojiXEmojiSetting.LIZ().LJIIIIZZ();
        if (strLJIIIIZZ == null) {
            strLJIIIIZZ = EmojiXEmojiSetting.LIZ.LJIIIIZZ();
        } else if (TiktokSkinHelper.isNightMode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJIIIIZZ);
            sb.append("?theme=dark");
            strLJIIIIZZ = StringBuilderCache.release(sb);
        }
        C1726060uuP.LIZIZ(strLJIIIIZZ, "open_xmoji_privacy");
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImEmojiService
    public final List<String> LJIJJLI(Message message) {
        String str;
        Lazy lazy = AwemeFastEmojiDataManager.LIZ;
        if (message != null) {
            Map<String, String> ext = message.getExt();
            if (ext != null) {
                str = ext.get("a:video_emoji_rec");
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                try {
                    C960070ayw[] c960070aywArr = (C960070ayw[]) GsonUtil.fromJson(str, new TypeToken<C960070ayw[]>() { // from class: X.0v5m
                    }.getType());
                    Intrinsics.checkNotNull(c960070aywArr);
                    ArrayList arrayList = new ArrayList();
                    for (C960070ayw c960070ayw : c960070aywArr) {
                        String strLIZ = c960070ayw.LIZ();
                        if (strLIZ != null) {
                            arrayList.add(strLIZ);
                        }
                    }
                    return arrayList;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.awemereplay.awe41", "finmsext1rec12em", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImEmojiService
    public final void LIZLLL(Activity activity, Map map) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ.LIZLLL(activity, map);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImEmojiService
    public final void LJII(PhotoParam param, InterfaceC558330LoK interfaceC558330LoK) throws JSONException {
        Intrinsics.checkNotNullParameter(param, "param");
        C1744740vOX.LIZ(param, interfaceC558330LoK, true);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImEmojiService
    public final void LJIILLIIL(String str, boolean z) {
        EmojiServiceProxy.get().LJIILL();
        ElfEmojiDataManager.LJIIIZ(str, z);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImEmojiService
    public final Dialog LJIJ(EmojiDetailDialogNew dialog, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C1451405fR.LIZ(dialog, 21, lifecycleOwner);
        return dialog;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImEmojiService
    public final void LJFF(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        EmojiServiceProxy.get().LJJIJ();
        C1737610vD2.LIZ.LJFF(activity, bundle);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImEmojiService
    public final void openAIEmojiComposePage(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        EmojiServiceProxy.get().LIZIZ();
        C1739020vFJ.LIZ.LIZJ(activity, bundle);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImEmojiService
    public final void addEmojis(List<? extends MediaModel> list, ISimpleCallback<Boolean> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1743530vMa c1743530vMa = new C1743530vMa(list, null);
        c1743530vMa.LJ.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS897S0100000_13(callback, (ISimpleCallback<Boolean>) 527), 107));
        c1743530vMa.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImEmojiService
    public final Pair<Integer, Integer> LJIILL(int i, int i2, int i3) {
        Pair<Integer, Integer> pairLJIILL = this.LIZ.LJIILL(i, i2, i3);
        Intrinsics.checkNotNullExpressionValue(pairLJIILL, "getEmojiCardSize(...)");
        return pairLJIILL;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImEmojiService
    public final void LJIIIIZZ(Context context, Aweme aweme, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.LJIIIIZZ(context, aweme, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.service.service.IImEmojiService
    public final SharePackage LJIJJ(Emoji emoji, String str, int i, Bundle extras) {
        EmojiContent emojiContent;
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(extras, "extras");
        if (i != 11) {
            if (i != 15 && i != 16) {
                EmojiContent emojiContentObtain = EmojiContent.obtain(emoji);
                emojiContentObtain.stickerType = i;
                emojiContentObtain.emojiType = str;
                Intrinsics.checkNotNull(emojiContentObtain);
                emojiContent = emojiContentObtain;
            } else {
                CloneXEmojiContent cloneXEmojiContentObtain = CloneXEmojiContent.obtain(emoji);
                if (emoji instanceof CloneXEmoji) {
                    cloneXEmojiContentObtain.stickerType = i;
                    cloneXEmojiContentObtain.emojiType = str;
                    cloneXEmojiContentObtain.setCloneXEmojiId(((CloneXEmoji) emoji).getStickerId());
                }
                Intrinsics.checkNotNull(cloneXEmojiContentObtain);
                emojiContent = cloneXEmojiContentObtain;
            }
        } else {
            EmojiContent emojiContentObtain2 = StickerEmojiContent.obtain(emoji);
            Intrinsics.checkNotNull(emojiContentObtain2);
            emojiContent = emojiContentObtain2;
        }
        emojiContent.emojiSource = emoji.getStickerInfoSource();
        SharePackage sharePackageGenerateSharePackage = emojiContent.generateSharePackage();
        Intrinsics.checkNotNullExpressionValue(sharePackageGenerateSharePackage, "generateSharePackage(...)");
        sharePackageGenerateSharePackage.getExtras().putAll(extras);
        C1841940xvJ.LIZJ(sharePackageGenerateSharePackage, emojiContent);
        return sharePackageGenerateSharePackage;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImEmojiService
    public final void LJIL(FragmentActivity activity, final C1739010vFI sendListener, C1739330vFo fragmentChangeListener, Bundle extra, FragmentManager fragmentManager) {
        EmojiChooseParams emojiChooseParams;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sendListener, "sendListener");
        Intrinsics.checkNotNullParameter(fragmentChangeListener, "fragmentChangeListener");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Serializable serializable = extra.getSerializable("key_emoji_choose_params");
        if (serializable instanceof EmojiChooseParams) {
            emojiChooseParams = (EmojiChooseParams) serializable;
        } else {
            emojiChooseParams = null;
        }
        C1737170vCK c1737170vCK = new C1737170vCK();
        c1737170vCK.LIZJ = emojiChooseParams;
        c1737170vCK.LIZ = new InterfaceC1734870v8c() { // from class: X.0vCM
            @Override // X.InterfaceC1734870v8c
            public final void LIZIZ(View view, BaseEmoji baseEmoji, Map map) {
                sendListener.LIZIZ(view, baseEmoji.getDetailEmoji());
            }

            @Override // X.InterfaceC1734870v8c
            public final void LIZ(View view, C1734760v8R stickerBean, BaseEmoji emoji, Map map) {
                Intrinsics.checkNotNullParameter(stickerBean, "stickerBean");
                Intrinsics.checkNotNullParameter(emoji, "emoji");
                sendListener.LIZ(view, emoji.getDetailEmoji(), map);
            }
        };
        c1737170vCK.LIZIZ = fragmentChangeListener;
        c1737170vCK.LJII = false;
        c1737170vCK.LJI = "share";
        c1737170vCK.LIZLLL = "";
        c1737170vCK.LJ = extra.getString("source");
        DiscoverEmoticonFragment.Companion.getClass();
        C1737180vCL.LIZ(activity, c1737170vCK, fragmentManager);
    }
}

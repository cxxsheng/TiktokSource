package com.ss.android.ugc.aweme.im.business.danmuemojipage;

import X.C0K63;
import X.C1726060uuP;
import X.C1743710vMs;
import X.C1754270vdu;
import X.C20553215Nv;
import X.C535780Kt3;
import X.C967750bBK;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.route.IRouteAction;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPetElfFireConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public final class IMPetElfEmojiUpdateNoticeRoute implements IRouteAction {
    public static final C1743710vMs Companion = new Object() { // from class: X.0vMs
    };

    private final boolean hasElfEmoji() {
        if (PlatformAbility.LIZIZ.getAccount().getCurUser().elfEmojiStatus == 1) {
            return true;
        }
        return false;
    }

    public final void showTipsToast(Context context) {
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, "合养精灵才能查看表情包", null, null, 0, false, null, false, 252, null);
    }

    private final void landing2ElfEmojiTab(long j, long j2) {
        EventBusWrapper.post(new C535780Kt3(0, null, false, C0K63.LIZ(10, Long.valueOf(j2)), Long.valueOf(j), AFLambdaS365S0000000_12.get$arr$(362), 7));
    }

    public final void jump2targetAction(long j, long j2, String str) {
        if (hasElfEmoji()) {
            landing2ElfEmojiTab(j, j2);
            IMLog2.LIZ(IMModuleTag.IM_ELF_EMOJI, "jump 2 elf emojiPanel", null);
        } else {
            openAddElfEmojiDialog(j, str, "emoji_notice");
            IMLog2.LIZ(IMModuleTag.IM_ELF_EMOJI, "jump 2 add elf emoji dialog", null);
        }
    }

    private final void openAddElfEmojiDialog(long j, String str, String source) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(source, "source");
        C967750bBK c967750bBKLIZIZ = ImPetElfFireConfig.LIZ().LIZIZ();
        if (c967750bBKLIZIZ != null && (strLIZ = c967750bBKLIZIZ.LIZ()) != null && strLIZ.length() != 0) {
            String string = Uri.parse(strLIZ).buildUpon().appendQueryParameter("conversation_short_id", String.valueOf(j)).appendQueryParameter("conversation_id", str).appendQueryParameter("user_id", PlatformAbility.LIZIZ.getAccount().getCurUser().getUid()).appendQueryParameter("enter_source", source).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            IMModuleTag iMModuleTag = IMModuleTag.IM_ELF_EMOJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("open add elf emoji dialog, url: ");
            sb.append(string);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            C1726060uuP.LIZJ(string, "click_chat_notice", "smart_router");
            return;
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.IM_ELF_EMOJI;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("jump error, source:");
        sb2.append(source);
        IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(final Context context, String str, Bundle bundle) throws NumberFormatException {
        long j;
        IMModuleTag iMModuleTag = IMModuleTag.IM_ELF_EMOJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMPetElfEmojiUpdateRoute: url:");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (context != null && str != null && bundle != null) {
            final String string = bundle.getString("conversation_id");
            final Ref.LongRef longRef = new Ref.LongRef();
            String string2 = bundle.getString("conversation_short_id");
            final long j2 = 0;
            if (string2 != null) {
                j = Long.parseLong(string2);
            } else {
                j = 0;
            }
            longRef.element = j;
            String string3 = bundle.getString("resource_id");
            if (string3 != null) {
                j2 = Long.parseLong(string3);
            }
            boolean zLLFZ = C1754270vdu.LIZIZ().LLFZ(context);
            if (string != null && string.length() != 0) {
                if (!zLLFZ) {
                    showTipsToast(context);
                    return Boolean.TRUE;
                }
                C20553215Nv.LIZIZ.LJJIJLIJ(string, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.danmuemojipage.IMPetElfEmojiUpdateNoticeRoute.open.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        if (bool.booleanValue()) {
                            IMPetElfEmojiUpdateNoticeRoute.this.jump2targetAction(longRef.element, j2, string);
                        } else {
                            IMPetElfEmojiUpdateNoticeRoute.this.showTipsToast(context);
                        }
                        return Unit.INSTANCE;
                    }
                });
                return Boolean.TRUE;
            }
            IMLog2.LIZJ(iMModuleTag, "IMPetElfEmojiUpdateNoticeRoute, conversationId is null");
            return Boolean.FALSE;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("IMPetElfEmojiUpdateNoticeRoute, context:");
        sb2.append(context);
        sb2.append(", url:");
        sb2.append(str);
        sb2.append(", extra:");
        sb2.append(bundle);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb2));
        return Boolean.FALSE;
    }
}

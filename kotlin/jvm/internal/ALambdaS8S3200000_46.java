package kotlin.jvm.internal;

import X.C1AWD;
import X.C2184761AVr;
import X.C2187601Acl;
import X.C2188591AeM;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListStatusInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.MusicPlaylistChangeDispatcher;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.PlaylistChangeActionEnum;
import com.ss.android.ugc.aweme.dsp.playlist.edit.MusicPlaylistEditResponse;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.incentive_social.sendgold.vm.GoldInteractionBaseViewModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes42.dex */
public class ALambdaS8S3200000_46 extends Lambda implements Function1 {
    public final int $t;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;
    public String s2;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S3200000_46 aLambdaS8S3200000_46, Object obj) {
        GoldInteractionBaseViewModel goldInteractionBaseViewModel = (GoldInteractionBaseViewModel) aLambdaS8S3200000_46.l4;
        Aweme aweme = goldInteractionBaseViewModel.g;
        C2184761AVr c2184761AVr = (C2184761AVr) aLambdaS8S3200000_46.l3;
        boolean zAl1 = goldInteractionBaseViewModel.al1();
        GoldInteractionBaseViewModel goldInteractionBaseViewModel2 = (GoldInteractionBaseViewModel) aLambdaS8S3200000_46.l4;
        C1AWD.LJIIIIZZ(aweme, c2184761AVr, zAl1, goldInteractionBaseViewModel2.h, aLambdaS8S3200000_46.s2, goldInteractionBaseViewModel2.i, 1, aLambdaS8S3200000_46.s0, aLambdaS8S3200000_46.s1);
        ALog.i("GoldInteractionBaseViewModel", "sendInteractionMsg success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS8S3200000_46 aLambdaS8S3200000_46, Object obj) {
        GoldInteractionBaseViewModel goldInteractionBaseViewModel = (GoldInteractionBaseViewModel) aLambdaS8S3200000_46.l4;
        Aweme aweme = goldInteractionBaseViewModel.g;
        C2184761AVr c2184761AVr = (C2184761AVr) aLambdaS8S3200000_46.l3;
        boolean zAl1 = goldInteractionBaseViewModel.al1();
        GoldInteractionBaseViewModel goldInteractionBaseViewModel2 = (GoldInteractionBaseViewModel) aLambdaS8S3200000_46.l4;
        C1AWD.LJIIIIZZ(aweme, c2184761AVr, zAl1, goldInteractionBaseViewModel2.h, aLambdaS8S3200000_46.s2, goldInteractionBaseViewModel2.i, 0, aLambdaS8S3200000_46.s0, aLambdaS8S3200000_46.s1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendInteractionMsg fail error=");
        sb.append(((Throwable) obj).getMessage());
        ALog.e("GoldInteractionBaseViewModel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S3200000_46 aLambdaS8S3200000_46, Object obj) {
        List<String> urlList;
        int i;
        int i2;
        MobParam mobParam;
        MusicPlaylistEditResponse musicPlaylistEditResponse = (MusicPlaylistEditResponse) obj;
        ((C2188591AeM) aLambdaS8S3200000_46.l4).g.postValue(Boolean.FALSE);
        C2188591AeM c2188591AeM = (C2188591AeM) aLambdaS8S3200000_46.l4;
        Intrinsics.checkNotNull(musicPlaylistEditResponse);
        String str = aLambdaS8S3200000_46.s2;
        String str2 = aLambdaS8S3200000_46.s0;
        AvatarUri avatarUri = (AvatarUri) aLambdaS8S3200000_46.l3;
        String enterFrom = null;
        if (avatarUri != null) {
            urlList = avatarUri.getUrlList();
        } else {
            urlList = null;
        }
        c2188591AeM.getClass();
        int i3 = 1;
        if (musicPlaylistEditResponse.status_code == 0) {
            c2188591AeM.h.postValue(Boolean.TRUE);
            SongListInfo songListInfo = C2187601Acl.LIZ;
            if (songListInfo != null) {
                if (str != null) {
                    songListInfo.setTitle(str);
                    songListInfo.setTitleModified(true);
                } else {
                    songListInfo.setTitleModified(false);
                }
                if (str2 != null) {
                    songListInfo.setDesc(str2);
                }
                if (urlList != null) {
                    songListInfo.getPicUrl().setUrlList(CollectionsKt___CollectionsKt.toMutableList((Collection) urlList));
                    songListInfo.setPicUrlSource(2);
                }
                if (musicPlaylistEditResponse.LJJLIIIJLJLI() != null) {
                    songListInfo.setStatusInfo(musicPlaylistEditResponse.LJJLIIIJLJLI());
                }
                SongListStatusInfo statusInfo = songListInfo.getStatusInfo();
                if (statusInfo != null) {
                    statusInfo.setStatus(2);
                }
                Lazy lazy = MusicPlaylistChangeDispatcher.LIZ;
                String id = songListInfo.getId();
                if (id == null) {
                    id = "";
                }
                MusicPlaylistChangeDispatcher.LIZ(id, songListInfo, PlaylistChangeActionEnum.BASE_INFO);
            }
        } else {
            String string = musicPlaylistEditResponse.message;
            if (string == null) {
                string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f116093);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            c2188591AeM.d.postValue(string);
        }
        PageContext pageContext = ((C2188591AeM) aLambdaS8S3200000_46.l4).e;
        if (pageContext != null && (mobParam = pageContext.c) != null) {
            enterFrom = mobParam.getEnterFrom();
        }
        String str3 = aLambdaS8S3200000_46.s1;
        if (((AvatarUri) aLambdaS8S3200000_46.l3) != null) {
            i = 1;
        } else {
            i = 0;
        }
        if (aLambdaS8S3200000_46.s2 != null) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (aLambdaS8S3200000_46.s0 == null) {
            i3 = 0;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("playlist_id", str3);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("cover", i);
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_TITLE, i2);
        eventMapBuilderNewBuilder.appendParam("introduction", i3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("change_playlist_info", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logChangePlaylistInfo", "(Ljava/lang/String;Ljava/lang/String;ZZZ)V", "0");
        Lazy lazy2 = MusicKVUtils.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS8S3200000_46.s1);
        sb.append('-');
        sb.append(AccountProxyService.userService().getCurSecUserId());
        MusicKVUtils.LJI(Boolean.TRUE, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S3200000_46(GoldInteractionBaseViewModel goldInteractionBaseViewModel, C2184761AVr c2184761AVr, String str, String str2, String str3, int i) {
        super(1);
        this.$t = i;
        this.l4 = goldInteractionBaseViewModel;
        this.l3 = c2184761AVr;
        this.s2 = str;
        this.s0 = str2;
        this.s1 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S3200000_46(C2188591AeM c2188591AeM, String str, String str2, AvatarUri avatarUri, String str3, int i) {
        super(1);
        this.$t = i;
        this.l4 = c2188591AeM;
        this.s2 = str;
        this.s0 = str2;
        this.l3 = avatarUri;
        this.s1 = str3;
    }
}

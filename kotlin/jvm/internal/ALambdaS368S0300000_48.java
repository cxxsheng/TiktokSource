package kotlin.jvm.internal;

import X.C1DO3;
import X.C1DQS;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicFragment;
import com.ss.android.ugc.aweme.choosemusic.fragment.LyricChooseMusicFragment;
import com.ss.android.ugc.aweme.choosemusic.list.MusicListFragmentV2;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest;
import com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes44.dex */
public class ALambdaS368S0300000_48 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS368S0300000_48(C1DO3 c1do3, MusicBuzModel musicBuzModel, MusicListFragmentV2 musicListFragmentV2, int i) {
        super(3);
        this.$t = i;
        this.l1 = c1do3;
        this.l0 = musicBuzModel;
        this.l2 = musicListFragmentV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS368S0300000_48(C1DO3 c1do3, MusicBuzModel musicBuzModel, LyricChooseMusicFragment lyricChooseMusicFragment, int i) {
        super(3);
        this.$t = i;
        this.l1 = c1do3;
        this.l0 = musicBuzModel;
        this.l2 = lyricChooseMusicFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS368S0300000_48(C1DO3 c1do3, MusicBuzModel musicBuzModel, ChooseMusicRequest chooseMusicRequest, int i) {
        super(3);
        this.$t = i;
        this.l1 = c1do3;
        this.l0 = musicBuzModel;
        this.l2 = chooseMusicRequest;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS368S0300000_48(C1DO3 c1do3, MusicBuzModel musicBuzModel, ChooseMusicFragment chooseMusicFragment, int i) {
        super(3);
        this.$t = i;
        this.l1 = c1do3;
        this.l0 = musicBuzModel;
        this.l2 = chooseMusicFragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS368S0300000_48 aLambdaS368S0300000_48, Object obj, Object obj2, Object obj3) {
        C1DQS c1dqsLJIIJ;
        Object obj4;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        long jLongValue = ((Number) obj2).longValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        C1DO3 c1do3 = (C1DO3) aLambdaS368S0300000_48.l1;
        if (c1do3 != null) {
            c1do3.onCancel();
        }
        IMusicExternalService iMusicExternalService = (IMusicExternalService) ServiceManagerExt.getOrNull(IMusicExternalService.class);
        if (iMusicExternalService != null && (c1dqsLJIIJ = iMusicExternalService.LJIIJ()) != null) {
            HashMap map = new HashMap();
            MusicBuzModel musicBuzModel = (MusicBuzModel) aLambdaS368S0300000_48.l0;
            ChooseMusicRequest chooseMusicRequest = (ChooseMusicRequest) aLambdaS368S0300000_48.l2;
            map.put("enter_from", "video_shoot_page");
            map.put("music_id", String.valueOf(musicBuzModel.getMusic().getMid()));
            map.put("creation_id", String.valueOf(chooseMusicRequest.getCreationId()));
            map.put("music_edit_duration", String.valueOf(jLongValue));
            String str = ProfileManager.VERSION;
            if (!zBooleanValue) {
                obj4 = "0";
            } else {
                obj4 = ProfileManager.VERSION;
            }
            map.put("is_edit", obj4);
            map.put("shoot_way", String.valueOf(chooseMusicRequest.getShootWay()));
            map.put("content_type", String.valueOf(chooseMusicRequest.getContentType()));
            map.put("content_source", String.valueOf(chooseMusicRequest.getContentSource()));
            if (!zBooleanValue2) {
                str = "0";
            }
            map.put("is_click_blank_space", str);
            c1dqsLJIIJ.onEventV3("cancel_music_clip", map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS368S0300000_48 aLambdaS368S0300000_48, Object obj, Object obj2, Object obj3) {
        C1DQS c1dqsLJIIJ;
        Object obj4;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        long jLongValue = ((Number) obj2).longValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        C1DO3 c1do3 = (C1DO3) aLambdaS368S0300000_48.l1;
        if (c1do3 != null) {
            c1do3.onCancel();
        }
        IMusicExternalService iMusicExternalService = (IMusicExternalService) ServiceManagerExt.getOrNull(IMusicExternalService.class);
        if (iMusicExternalService != null && (c1dqsLJIIJ = iMusicExternalService.LJIIJ()) != null) {
            HashMap map = new HashMap();
            MusicBuzModel musicBuzModel = (MusicBuzModel) aLambdaS368S0300000_48.l0;
            ChooseMusicFragment chooseMusicFragment = (ChooseMusicFragment) aLambdaS368S0300000_48.l2;
            map.put("enter_from", "video_shoot_page");
            map.put("music_id", String.valueOf(musicBuzModel.getMusic().getMid()));
            map.put("creation_id", String.valueOf(chooseMusicFragment.IV().getCreationId()));
            map.put("music_edit_duration", String.valueOf(jLongValue));
            String str = ProfileManager.VERSION;
            if (!zBooleanValue) {
                obj4 = "0";
            } else {
                obj4 = ProfileManager.VERSION;
            }
            map.put("is_edit", obj4);
            map.put("shoot_way", String.valueOf(chooseMusicFragment.IV().getShootWay()));
            map.put("content_type", String.valueOf(chooseMusicFragment.IV().getContentType()));
            map.put("content_source", String.valueOf(chooseMusicFragment.IV().getContentSource()));
            if (!zBooleanValue2) {
                str = "0";
            }
            map.put("is_click_blank_space", str);
            c1dqsLJIIJ.onEventV3("cancel_music_clip", map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS368S0300000_48 aLambdaS368S0300000_48, Object obj, Object obj2, Object obj3) {
        C1DQS c1dqsLJIIJ;
        Object obj4;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        long jLongValue = ((Number) obj2).longValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        C1DO3 c1do3 = (C1DO3) aLambdaS368S0300000_48.l1;
        if (c1do3 != null) {
            c1do3.onCancel();
        }
        IMusicExternalService iMusicExternalService = (IMusicExternalService) ServiceManagerExt.getOrNull(IMusicExternalService.class);
        if (iMusicExternalService != null && (c1dqsLJIIJ = iMusicExternalService.LJIIJ()) != null) {
            HashMap map = new HashMap();
            MusicBuzModel musicBuzModel = (MusicBuzModel) aLambdaS368S0300000_48.l0;
            LyricChooseMusicFragment lyricChooseMusicFragment = (LyricChooseMusicFragment) aLambdaS368S0300000_48.l2;
            map.put("enter_from", "video_shoot_page");
            map.put("music_id", String.valueOf(musicBuzModel.getMusic().getMid()));
            map.put("creation_id", String.valueOf(lyricChooseMusicFragment.HV().getCreationId()));
            map.put("music_edit_duration", String.valueOf(jLongValue));
            String str = ProfileManager.VERSION;
            if (!zBooleanValue) {
                obj4 = "0";
            } else {
                obj4 = ProfileManager.VERSION;
            }
            map.put("is_edit", obj4);
            map.put("shoot_way", String.valueOf(lyricChooseMusicFragment.HV().getShootWay()));
            map.put("content_type", String.valueOf(lyricChooseMusicFragment.HV().getContentType()));
            map.put("content_source", String.valueOf(lyricChooseMusicFragment.HV().getContentSource()));
            if (!zBooleanValue2) {
                str = "0";
            }
            map.put("is_click_blank_space", str);
            c1dqsLJIIJ.onEventV3("cancel_music_clip", map);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS368S0300000_48 aLambdaS368S0300000_48, Object obj, Object obj2, Object obj3) {
        C1DQS c1dqsLJIIJ;
        String creationId;
        Object obj4;
        String shootWay;
        String contentType;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        long jLongValue = ((Number) obj2).longValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        C1DO3 c1do3 = (C1DO3) aLambdaS368S0300000_48.l1;
        if (c1do3 != null) {
            c1do3.onCancel();
        }
        IMusicExternalService iMusicExternalService = (IMusicExternalService) ServiceManagerExt.getOrNull(IMusicExternalService.class);
        if (iMusicExternalService != null && (c1dqsLJIIJ = iMusicExternalService.LJIIJ()) != null) {
            HashMap map = new HashMap();
            MusicBuzModel musicBuzModel = (MusicBuzModel) aLambdaS368S0300000_48.l0;
            MusicListFragmentV2 musicListFragmentV2 = (MusicListFragmentV2) aLambdaS368S0300000_48.l2;
            map.put("enter_from", "video_shoot_page");
            map.put("music_id", String.valueOf(musicBuzModel.getMusic().getMid()));
            ChooseMusicRequest chooseMusicRequest = musicListFragmentV2.wV().getChooseMusicRequest();
            String contentSource = null;
            if (chooseMusicRequest != null) {
                creationId = chooseMusicRequest.getCreationId();
            } else {
                creationId = null;
            }
            map.put("creation_id", String.valueOf(creationId));
            map.put("music_edit_duration", String.valueOf(jLongValue));
            String str = ProfileManager.VERSION;
            if (!zBooleanValue) {
                obj4 = "0";
            } else {
                obj4 = ProfileManager.VERSION;
            }
            map.put("is_edit", obj4);
            ChooseMusicRequest chooseMusicRequest2 = musicListFragmentV2.wV().getChooseMusicRequest();
            if (chooseMusicRequest2 != null) {
                shootWay = chooseMusicRequest2.getShootWay();
            } else {
                shootWay = null;
            }
            map.put("shoot_way", String.valueOf(shootWay));
            ChooseMusicRequest chooseMusicRequest3 = musicListFragmentV2.wV().getChooseMusicRequest();
            if (chooseMusicRequest3 != null) {
                contentType = chooseMusicRequest3.getContentType();
            } else {
                contentType = null;
            }
            map.put("content_type", String.valueOf(contentType));
            ChooseMusicRequest chooseMusicRequest4 = musicListFragmentV2.wV().getChooseMusicRequest();
            if (chooseMusicRequest4 != null) {
                contentSource = chooseMusicRequest4.getContentSource();
            }
            map.put("content_source", String.valueOf(contentSource));
            if (!zBooleanValue2) {
                str = "0";
            }
            map.put("is_click_blank_space", str);
            c1dqsLJIIJ.onEventV3("cancel_music_clip", map);
        }
        return Unit.INSTANCE;
    }
}

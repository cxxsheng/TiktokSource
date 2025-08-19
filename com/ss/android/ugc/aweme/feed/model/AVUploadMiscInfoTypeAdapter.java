package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.shortvideo.model.MvModel;
import com.ss.android.ugc.aweme.shortvideo.model.OpenPlatformStruct;
import com.ss.android.ugc.aweme.sticker.model.WelfareActivity;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class AVUploadMiscInfoTypeAdapter extends TypeAdapter<AVUploadMiscInfoStruct> {
    public final Gson gson;

    public AVUploadMiscInfoTypeAdapter(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.gson = gson;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.google.gson.TypeAdapter
    /* renamed from: read */
    public final AVUploadMiscInfoStruct com_squareup_wire_ByteStringTypeAdapter__read$___twin___(JsonReader jsonReader) {
        VPAInfo vPAInfoLIZ;
        AVUploadMiscInfoStruct.F2ProjectInfo f2ProjectInfo;
        OpenPlatformStruct openPlatformStructLIZ;
        MvModel mvModel;
        WelfareActivity welfareActivityLIZ;
        if (jsonReader != null) {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
            } else {
                AVUploadMiscInfoStruct aVUploadMiscInfoStruct = new AVUploadMiscInfoStruct();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName = jsonReader.nextName();
                    if (strNextName != null) {
                        switch (strNextName.hashCode()) {
                            case -2054247467:
                                if (!strNextName.equals("common_business_mob")) {
                                    break;
                                } else {
                                    aVUploadMiscInfoStruct.commonBusinessMobJson = jsonReader.nextString();
                                    break;
                                }
                            case -1775049856:
                                if (!strNextName.equals("original_gid_distance")) {
                                    break;
                                } else {
                                    aVUploadMiscInfoStruct.setOriginalGidDistance(jsonReader.nextInt());
                                    break;
                                }
                            case -1414887161:
                                if (!strNextName.equals("all_mv")) {
                                    break;
                                } else {
                                    aVUploadMiscInfoStruct.allMv = jsonReader.nextString();
                                    break;
                                }
                            case -1378718157:
                                if (!strNextName.equals("status_template_id")) {
                                    break;
                                } else {
                                    aVUploadMiscInfoStruct.mStatusId = jsonReader.nextString();
                                    break;
                                }
                            case -1317614330:
                                if (!strNextName.equals("vpa_info")) {
                                    break;
                                } else {
                                    JsonToken jsonTokenPeek = jsonReader.peek();
                                    JsonToken jsonToken = JsonToken.NULL;
                                    if (jsonTokenPeek != jsonToken) {
                                        if (jsonReader.peek() == jsonToken) {
                                            jsonReader.nextNull();
                                            vPAInfoLIZ = null;
                                        } else {
                                            VPAInfoBuilder vPAInfoBuilder = new VPAInfoBuilder();
                                            jsonReader.beginObject();
                                            while (jsonReader.hasNext()) {
                                                String strNextName2 = jsonReader.nextName();
                                                if (Intrinsics.areEqual(strNextName2, "show_opt_out_button")) {
                                                    vPAInfoBuilder.LIZJ(jsonReader.nextBoolean());
                                                } else if (Intrinsics.areEqual(strNextName2, "show_info_bar_type")) {
                                                    vPAInfoBuilder.LIZIZ(jsonReader.nextInt());
                                                } else {
                                                    jsonReader.skipValue();
                                                }
                                            }
                                            jsonReader.endObject();
                                            vPAInfoLIZ = vPAInfoBuilder.LIZ();
                                        }
                                        aVUploadMiscInfoStruct.vpaInfo = vPAInfoLIZ;
                                        break;
                                    } else {
                                        jsonReader.nextNull();
                                        break;
                                    }
                                }
                            case -807323207:
                                if (!strNextName.equals("activity_feed_json")) {
                                    break;
                                } else {
                                    aVUploadMiscInfoStruct.activityFeedJson = jsonReader.nextString();
                                    break;
                                }
                            case -476175619:
                                if (!strNextName.equals("music_begin_time")) {
                                    break;
                                } else {
                                    aVUploadMiscInfoStruct.musicBeginTime = jsonReader.nextString();
                                    break;
                                }
                            case -417293943:
                                if (!strNextName.equals("original_group_id")) {
                                    break;
                                } else {
                                    aVUploadMiscInfoStruct.setOriginalGroupId(jsonReader.nextString());
                                    break;
                                }
                            case 104273777:
                                if (!strNextName.equals("mv_id")) {
                                    break;
                                } else {
                                    aVUploadMiscInfoStruct.mvThemeId = jsonReader.nextString();
                                    break;
                                }
                            case 327744210:
                                if (!strNextName.equals("koi_fish")) {
                                    break;
                                } else {
                                    aVUploadMiscInfoStruct.koiFish = jsonReader.nextInt();
                                    break;
                                }
                            case 423688459:
                                if (!strNextName.equals("is_teen_video")) {
                                    break;
                                } else {
                                    aVUploadMiscInfoStruct.isTeenVideo = jsonReader.nextInt();
                                    break;
                                }
                            case 490110588:
                                if (!strNextName.equals("hproject_info")) {
                                    break;
                                } else {
                                    JsonToken jsonTokenPeek2 = jsonReader.peek();
                                    JsonToken jsonToken2 = JsonToken.NULL;
                                    if (jsonTokenPeek2 != jsonToken2) {
                                        Gson gson = this.gson;
                                        if (jsonReader.peek() == jsonToken2) {
                                            jsonReader.nextNull();
                                            f2ProjectInfo = null;
                                        } else {
                                            f2ProjectInfo = new AVUploadMiscInfoStruct.F2ProjectInfo();
                                            jsonReader.beginObject();
                                            while (jsonReader.hasNext()) {
                                                String strNextName3 = jsonReader.nextName();
                                                if (strNextName3 != null) {
                                                    int iHashCode = strNextName3.hashCode();
                                                    if (iHashCode != -737588055) {
                                                        if (iHashCode != -448237103) {
                                                            if (iHashCode == 110371416 && strNextName3.equals(MiPushMessage.KEY_TITLE)) {
                                                                f2ProjectInfo.title = jsonReader.nextString();
                                                            }
                                                        } else if (strNextName3.equals("schema_url")) {
                                                            f2ProjectInfo.schemaUrl = jsonReader.nextString();
                                                        }
                                                    } else if (strNextName3.equals("icon_url")) {
                                                        f2ProjectInfo.iconUrl = (UrlModel) GsonProtectorUtils.fromJson(gson, jsonReader, UrlModel.class);
                                                    }
                                                }
                                                jsonReader.skipValue();
                                            }
                                            jsonReader.endObject();
                                        }
                                        aVUploadMiscInfoStruct.f2ProjectInfo = f2ProjectInfo;
                                        break;
                                    } else {
                                        jsonReader.nextNull();
                                        break;
                                    }
                                }
                                break;
                            case 702612918:
                                if (!strNextName.equals("ocr_location")) {
                                    break;
                                } else {
                                    aVUploadMiscInfoStruct.ocrLocation = jsonReader.nextString();
                                    break;
                                }
                            case 909838626:
                                if (!strNextName.equals("mv_upload_type")) {
                                    break;
                                } else {
                                    aVUploadMiscInfoStruct.mvUploadType = jsonReader.nextString();
                                    break;
                                }
                            case 1002690328:
                                if (!strNextName.equals("vimo_info")) {
                                    break;
                                } else {
                                    JsonToken jsonTokenPeek3 = jsonReader.peek();
                                    JsonToken jsonToken3 = JsonToken.NULL;
                                    if (jsonTokenPeek3 != jsonToken3) {
                                        if (jsonReader.peek() == jsonToken3) {
                                            jsonReader.nextNull();
                                            openPlatformStructLIZ = null;
                                        } else {
                                            OpenPlatformStructBuilder openPlatformStructBuilder = new OpenPlatformStructBuilder();
                                            jsonReader.beginObject();
                                            while (jsonReader.hasNext()) {
                                                String strNextName4 = jsonReader.nextName();
                                                if (strNextName4 != null) {
                                                    int iHashCode2 = strNextName4.hashCode();
                                                    if (iHashCode2 != 3226745) {
                                                        if (iHashCode2 != 3321850) {
                                                            if (iHashCode2 == 3373707 && strNextName4.equals("name")) {
                                                                openPlatformStructBuilder.LIZLLL(jsonReader.nextString());
                                                            }
                                                        } else if (strNextName4.equals("link")) {
                                                            openPlatformStructBuilder.LIZJ(jsonReader.nextString());
                                                        }
                                                    } else if (strNextName4.equals("icon")) {
                                                        openPlatformStructBuilder.LIZIZ(jsonReader.nextString());
                                                    }
                                                }
                                                jsonReader.skipValue();
                                            }
                                            jsonReader.endObject();
                                            openPlatformStructLIZ = openPlatformStructBuilder.LIZ();
                                        }
                                        aVUploadMiscInfoStruct.vimoInfo = openPlatformStructLIZ;
                                        break;
                                    } else {
                                        jsonReader.nextNull();
                                        break;
                                    }
                                }
                                break;
                            case 1333284310:
                                if (!strNextName.equals("video_tag")) {
                                    break;
                                } else {
                                    aVUploadMiscInfoStruct.mVideoTag = jsonReader.nextInt();
                                    break;
                                }
                            case 1415681320:
                                if (!strNextName.equals("green_screen")) {
                                    break;
                                } else {
                                    aVUploadMiscInfoStruct.greenScreen = jsonReader.nextInt();
                                    break;
                                }
                            case 1422864772:
                                if (!strNextName.equals("mv_info")) {
                                    break;
                                } else {
                                    JsonToken jsonTokenPeek4 = jsonReader.peek();
                                    JsonToken jsonToken4 = JsonToken.NULL;
                                    if (jsonTokenPeek4 != jsonToken4) {
                                        Gson gson2 = this.gson;
                                        if (jsonReader.peek() == jsonToken4) {
                                            jsonReader.nextNull();
                                            mvModel = null;
                                        } else {
                                            mvModel = new MvModel();
                                            jsonReader.beginObject();
                                            while (jsonReader.hasNext()) {
                                                String strNextName5 = jsonReader.nextName();
                                                if (strNextName5 != null) {
                                                    switch (strNextName5.hashCode()) {
                                                        case -1406328437:
                                                            if (!strNextName5.equals("author")) {
                                                                break;
                                                            } else {
                                                                mvModel.setAuthor((User) GsonProtectorUtils.fromJson(gson2, jsonReader, User.class));
                                                                break;
                                                            }
                                                        case -1036469282:
                                                            if (!strNextName5.equals("activity_info")) {
                                                                break;
                                                            } else {
                                                                JsonToken jsonTokenPeek5 = jsonReader.peek();
                                                                JsonToken jsonToken5 = JsonToken.NULL;
                                                                if (jsonTokenPeek5 != jsonToken5) {
                                                                    if (jsonReader.peek() == jsonToken5) {
                                                                        jsonReader.nextNull();
                                                                        welfareActivityLIZ = null;
                                                                    } else {
                                                                        WelfareActivityBuilder welfareActivityBuilder = new WelfareActivityBuilder();
                                                                        jsonReader.beginObject();
                                                                        while (jsonReader.hasNext()) {
                                                                            String strNextName6 = jsonReader.nextName();
                                                                            if (strNextName6 != null) {
                                                                                switch (strNextName6.hashCode()) {
                                                                                    case -1724546052:
                                                                                        if (!strNextName6.equals(MiPushMessage.KEY_DESC)) {
                                                                                            break;
                                                                                        } else {
                                                                                            welfareActivityBuilder.LIZJ(jsonReader.nextString());
                                                                                            break;
                                                                                        }
                                                                                    case -1708266737:
                                                                                        if (!strNextName6.equals("match_donate_expired")) {
                                                                                            break;
                                                                                        } else {
                                                                                            welfareActivityBuilder.LJII(Boolean.valueOf(jsonReader.nextBoolean()));
                                                                                            break;
                                                                                        }
                                                                                    case -1522051085:
                                                                                        if (!strNextName6.equals("proj_schema_url")) {
                                                                                            break;
                                                                                        } else {
                                                                                            welfareActivityBuilder.LJIILJJIL(jsonReader.nextString());
                                                                                            break;
                                                                                        }
                                                                                    case -900062675:
                                                                                        if (!strNextName6.equals("proj_name")) {
                                                                                            break;
                                                                                        } else {
                                                                                            welfareActivityBuilder.LJIILIIL(jsonReader.nextString());
                                                                                            break;
                                                                                        }
                                                                                    case -891311294:
                                                                                        if (!strNextName6.equals("new_match_donate_user")) {
                                                                                            break;
                                                                                        } else {
                                                                                            welfareActivityBuilder.LJIIIIZZ(Boolean.valueOf(jsonReader.nextBoolean()));
                                                                                            break;
                                                                                        }
                                                                                    case -866166998:
                                                                                        if (!strNextName6.equals("match_donate_money")) {
                                                                                            break;
                                                                                        } else {
                                                                                            welfareActivityBuilder.LJ(Long.valueOf(jsonReader.nextLong()));
                                                                                            break;
                                                                                        }
                                                                                    case -861966425:
                                                                                        if (!strNextName6.equals("match_donate_range")) {
                                                                                            break;
                                                                                        } else {
                                                                                            welfareActivityBuilder.LIZIZ(jsonReader.nextString());
                                                                                            break;
                                                                                        }
                                                                                    case -600879959:
                                                                                        if (!strNextName6.equals("org_short_name")) {
                                                                                            break;
                                                                                        } else {
                                                                                            welfareActivityBuilder.LJIIJ(jsonReader.nextString());
                                                                                            break;
                                                                                        }
                                                                                    case -387442964:
                                                                                        if (!strNextName6.equals("used_match_donate_money")) {
                                                                                            break;
                                                                                        } else {
                                                                                            welfareActivityBuilder.LJIILLIIL(Long.valueOf(jsonReader.nextLong()));
                                                                                            break;
                                                                                        }
                                                                                    case -309316291:
                                                                                        if (!strNextName6.equals("proj_id")) {
                                                                                            break;
                                                                                        } else {
                                                                                            welfareActivityBuilder.LJIIL(jsonReader.nextLong());
                                                                                            break;
                                                                                        }
                                                                                    case 110371416:
                                                                                        if (!strNextName6.equals(MiPushMessage.KEY_TITLE)) {
                                                                                            break;
                                                                                        } else {
                                                                                            welfareActivityBuilder.LJIILL(jsonReader.nextString());
                                                                                            break;
                                                                                        }
                                                                                    case 248772683:
                                                                                        if (!strNextName6.equals("match_donate_user_cnt")) {
                                                                                            break;
                                                                                        } else {
                                                                                            welfareActivityBuilder.LJI(Long.valueOf(jsonReader.nextLong()));
                                                                                            break;
                                                                                        }
                                                                                    case 481626236:
                                                                                        if (!strNextName6.equals("org_aweme_user_id")) {
                                                                                            break;
                                                                                        } else {
                                                                                            welfareActivityBuilder.LJIIIZ(Long.valueOf(jsonReader.nextLong()));
                                                                                            break;
                                                                                        }
                                                                                    case 1018565550:
                                                                                        if (!strNextName6.equals("match_donate_deadline")) {
                                                                                            break;
                                                                                        } else {
                                                                                            welfareActivityBuilder.LIZLLL(jsonReader.nextString());
                                                                                            break;
                                                                                        }
                                                                                    case 1792314382:
                                                                                        if (!strNextName6.equals("org_aweme_sec_user_id")) {
                                                                                            break;
                                                                                        } else {
                                                                                            welfareActivityBuilder.LJIIJJI(jsonReader.nextString());
                                                                                            break;
                                                                                        }
                                                                                    case 1897043716:
                                                                                        if (!strNextName6.equals("match_donate_sponsor")) {
                                                                                            break;
                                                                                        } else {
                                                                                            welfareActivityBuilder.LJFF(jsonReader.nextString());
                                                                                            break;
                                                                                        }
                                                                                }
                                                                            }
                                                                            jsonReader.skipValue();
                                                                        }
                                                                        jsonReader.endObject();
                                                                        welfareActivityLIZ = welfareActivityBuilder.LIZ();
                                                                    }
                                                                    mvModel.setWelfareActivity(welfareActivityLIZ);
                                                                    break;
                                                                } else {
                                                                    jsonReader.nextNull();
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        case -737588055:
                                                            if (!strNextName5.equals("icon_url")) {
                                                                break;
                                                            } else {
                                                                mvModel.setIconUrl((UrlModel) GsonProtectorUtils.fromJson(gson2, jsonReader, UrlModel.class));
                                                                break;
                                                            }
                                                        case -258511854:
                                                            if (!strNextName5.equals("new_mv_id")) {
                                                                break;
                                                            } else {
                                                                mvModel.setNewMvId(jsonReader.nextString());
                                                                break;
                                                            }
                                                        case 3355:
                                                            if (!strNextName5.equals("id")) {
                                                                break;
                                                            } else {
                                                                mvModel.setMvId(jsonReader.nextString());
                                                                break;
                                                            }
                                                        case 3079825:
                                                            if (!strNextName5.equals("desc")) {
                                                                break;
                                                            } else {
                                                                mvModel.setDesc(jsonReader.nextString());
                                                                break;
                                                            }
                                                        case 3202695:
                                                            if (!strNextName5.equals("hint")) {
                                                                break;
                                                            } else {
                                                                mvModel.setHint(jsonReader.nextString());
                                                                break;
                                                            }
                                                        case 3373707:
                                                            if (!strNextName5.equals("name")) {
                                                                break;
                                                            } else {
                                                                mvModel.setName(jsonReader.nextString());
                                                                break;
                                                            }
                                                        case 96965648:
                                                            if (!strNextName5.equals(MiPushMessage.KEY_EXTRA)) {
                                                                break;
                                                            } else {
                                                                mvModel.setExtra(jsonReader.nextString());
                                                                break;
                                                            }
                                                        case 346024953:
                                                            if (!strNextName5.equals("loki_id")) {
                                                                break;
                                                            } else {
                                                                mvModel.setLokiId(jsonReader.nextString());
                                                                break;
                                                            }
                                                        case 572384884:
                                                            if (!strNextName5.equals("is_collected")) {
                                                                break;
                                                            } else {
                                                                mvModel.setCollected(jsonReader.nextBoolean());
                                                                break;
                                                            }
                                                        case 678562929:
                                                            if (!strNextName5.equals("new_mv_type")) {
                                                                break;
                                                            } else {
                                                                mvModel.setNewMvType(jsonReader.nextString());
                                                                break;
                                                            }
                                                        case 1782880760:
                                                            if (!strNextName5.equals("old_mv_type")) {
                                                                break;
                                                            } else {
                                                                mvModel.setOldMvType(jsonReader.nextString());
                                                                break;
                                                            }
                                                        case 1861070681:
                                                            if (!strNextName5.equals("old_mv_id")) {
                                                                break;
                                                            } else {
                                                                mvModel.setOldMvId(jsonReader.nextString());
                                                                break;
                                                            }
                                                        case 1919900571:
                                                            if (!strNextName5.equals("user_count")) {
                                                                break;
                                                            } else {
                                                                mvModel.setUserCount(Long.valueOf(jsonReader.nextLong()));
                                                                break;
                                                            }
                                                    }
                                                }
                                                jsonReader.skipValue();
                                            }
                                            jsonReader.endObject();
                                        }
                                        aVUploadMiscInfoStruct.mvInfo = mvModel;
                                        break;
                                    } else {
                                        jsonReader.nextNull();
                                        break;
                                    }
                                }
                                break;
                            case 1423001441:
                                if (!strNextName.equals("mv_name")) {
                                    break;
                                } else {
                                    aVUploadMiscInfoStruct.mvName = jsonReader.nextString();
                                    break;
                                }
                            case 1423203344:
                                if (!strNextName.equals("mv_type")) {
                                    break;
                                } else {
                                    aVUploadMiscInfoStruct.mvType = jsonReader.nextInt();
                                    break;
                                }
                            case 1448115357:
                                if (!strNextName.equals("diamond_game_id")) {
                                    break;
                                } else {
                                    aVUploadMiscInfoStruct.diamondGameId = jsonReader.nextString();
                                    break;
                                }
                            case 1851924760:
                                if (!strNextName.equals("welfare_activity_id")) {
                                    break;
                                } else {
                                    aVUploadMiscInfoStruct.welfareActivityId = jsonReader.nextString();
                                    break;
                                }
                        }
                    }
                    jsonReader.skipValue();
                }
                jsonReader.endObject();
                return aVUploadMiscInfoStruct;
            }
        }
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, AVUploadMiscInfoStruct aVUploadMiscInfoStruct) {
        AVUploadMiscInfoStruct aVUploadMiscInfoStruct2 = aVUploadMiscInfoStruct;
        if (aVUploadMiscInfoStruct2 != null) {
            if (jsonWriter != null) {
                jsonWriter.beginObject();
                jsonWriter.name("mv_id");
                jsonWriter.value(aVUploadMiscInfoStruct2.mvThemeId);
                jsonWriter.name("mv_name");
                jsonWriter.value(aVUploadMiscInfoStruct2.mvName);
                jsonWriter.name("welfare_activity_id");
                jsonWriter.value(aVUploadMiscInfoStruct2.welfareActivityId);
                jsonWriter.name("mv_type");
                jsonWriter.value(Integer.valueOf(aVUploadMiscInfoStruct2.mvType));
                jsonWriter.name("mv_info");
                GsonProtectorUtils.toJson(this.gson, aVUploadMiscInfoStruct2.mvInfo, new TypeToken<MvModel>() { // from class: com.ss.android.ugc.aweme.feed.model.AVUploadMiscInfoTypeAdapter.write.1
                }.getType(), jsonWriter);
                jsonWriter.name("all_mv");
                jsonWriter.value(aVUploadMiscInfoStruct2.allMv);
                jsonWriter.name("status_template_id");
                jsonWriter.value(aVUploadMiscInfoStruct2.mStatusId);
                jsonWriter.name("video_tag");
                jsonWriter.value(Integer.valueOf(aVUploadMiscInfoStruct2.mVideoTag));
                jsonWriter.name("hproject_info");
                GsonProtectorUtils.toJson(this.gson, aVUploadMiscInfoStruct2.f2ProjectInfo, new TypeToken<AVUploadMiscInfoStruct.F2ProjectInfo>() { // from class: com.ss.android.ugc.aweme.feed.model.AVUploadMiscInfoTypeAdapter.write.2
                }.getType(), jsonWriter);
                jsonWriter.name("diamond_game_id");
                jsonWriter.value(aVUploadMiscInfoStruct2.diamondGameId);
                jsonWriter.name("koi_fish");
                jsonWriter.value(Integer.valueOf(aVUploadMiscInfoStruct2.koiFish));
                jsonWriter.name("vpa_info");
                GsonProtectorUtils.toJson(this.gson, aVUploadMiscInfoStruct2.vpaInfo, new TypeToken<VPAInfo>() { // from class: com.ss.android.ugc.aweme.feed.model.AVUploadMiscInfoTypeAdapter.write.3
                }.getType(), jsonWriter);
                jsonWriter.name("ocr_location");
                jsonWriter.value(aVUploadMiscInfoStruct2.ocrLocation);
                jsonWriter.name("green_screen");
                jsonWriter.value(Integer.valueOf(aVUploadMiscInfoStruct2.greenScreen));
                jsonWriter.name("original_group_id");
                jsonWriter.value(aVUploadMiscInfoStruct2.getOriginalGroupId());
                jsonWriter.name("original_gid_distance");
                jsonWriter.value(Integer.valueOf(aVUploadMiscInfoStruct2.getOriginalGidDistance()));
                jsonWriter.name("music_begin_time");
                jsonWriter.value(aVUploadMiscInfoStruct2.musicBeginTime);
                jsonWriter.name("vimo_info");
                GsonProtectorUtils.toJson(this.gson, aVUploadMiscInfoStruct2.vimoInfo, new TypeToken<OpenPlatformStruct>() { // from class: com.ss.android.ugc.aweme.feed.model.AVUploadMiscInfoTypeAdapter.write.4
                }.getType(), jsonWriter);
                jsonWriter.name("activity_feed_json");
                jsonWriter.value(aVUploadMiscInfoStruct2.activityFeedJson);
                jsonWriter.name("common_business_mob");
                jsonWriter.value(aVUploadMiscInfoStruct2.commonBusinessMobJson);
                jsonWriter.name("mv_upload_type");
                jsonWriter.value(aVUploadMiscInfoStruct2.mvUploadType);
                jsonWriter.name("is_teen_video");
                jsonWriter.value(Integer.valueOf(aVUploadMiscInfoStruct2.isTeenVideo));
                jsonWriter.endObject();
                return;
            }
            return;
        }
        if (jsonWriter == null) {
            return;
        }
        jsonWriter.nullValue();
    }
}

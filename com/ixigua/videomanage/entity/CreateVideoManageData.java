package com.ixigua.videomanage.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class CreateVideoManageData implements Serializable {
    public List<CreateVideoItem> mVideoList = new ArrayList();
    public boolean mHasMore = false;
    public int nextOffset = 0;
    public int count = 0;
    public long lastEndTime = 0;
    public int incomeReadyTime = 0;
    public boolean isNewAuthor = false;
    public int rewardProjectStatus = 1;

    public static CreateVideoManageData parseData(JSONObject jSONObject, boolean z) {
        CreateVideoItem itemData;
        boolean z2;
        if (jSONObject == null) {
            return null;
        }
        CreateVideoManageData createVideoManageData = new CreateVideoManageData();
        createVideoManageData.mHasMore = jSONObject.optBoolean("has_more", false);
        createVideoManageData.nextOffset = jSONObject.optInt("next_offset", 0);
        createVideoManageData.count = jSONObject.optInt("count", 0);
        createVideoManageData.incomeReadyTime = jSONObject.optInt("income_ready_ts", 0);
        createVideoManageData.isNewAuthor = jSONObject.optBoolean("is_new_author", false);
        createVideoManageData.rewardProjectStatus = jSONObject.optInt("reward_project_status", 1);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("article_list");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && (itemData = CreateVideoItem.parseItemData(jSONObjectOptJSONObject, z)) != null && itemData.isValid()) {
                    itemData.mIsNewAuthor = createVideoManageData.isNewAuthor;
                    int i2 = createVideoManageData.rewardProjectStatus;
                    itemData.mRewardProjectStatus = i2;
                    if (i2 == 2) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    itemData.mIsRewardAuthor = z2;
                    createVideoManageData.mVideoList.add(itemData);
                }
            }
            List<CreateVideoItem> list = createVideoManageData.mVideoList;
            if (list != null && list.size() > 0) {
                List<CreateVideoItem> list2 = createVideoManageData.mVideoList;
                createVideoManageData.lastEndTime = list2.get(list2.size() - 1).mDraftUpdateTime;
            }
        }
        return createVideoManageData;
    }
}
